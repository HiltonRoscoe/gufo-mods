package com.hiltonroscoe.gufo.mods;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Language module. The spine stays class-free. Domain classes live here.
 */
class LanguageGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/mods#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final int DOMAIN_CLASSES = 59;

    @Test
    void languagePassesTheGlobalGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/language.ttl"),
                ROOT.resolve("ontology/language-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        assertEquals(DOMAIN_CLASSES, domainClassCount(files));
        for (var file : files) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains("mods:Document"), file.toString());
            assertFalse(text.contains("does not exist yet"), file.toString());
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml#"), file.toString());
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xsdstr#"), file.toString());
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xsddt#"), file.toString());
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xlink#"), file.toString());
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xslt30#"), file.toString());
            assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/citation#"), file.toString());
            assertFalse(text.contains("rdfs:subClassOf xml1:"), file.toString());
            assertFalse(text.contains("rdfs:subClassOf xlink:"), file.toString());
        }
        String alignment = Files.readString(ROOT.resolve("ontology/alignment.ttl"), StandardCharsets.UTF_8);
        assertTrue(alignment.contains("markup:alignsWith"));

        var catalog = ROOT.resolve("cq/language-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.contains("publication-is-not-a-language"), ids.toString());
        assertTrue(ids.contains("record-info-at-most-once"), ids.toString());
        assertTrue(ids.contains("record-needs-an-element"), ids.toString());
        assertTrue(ids.contains("mods-element-not-marc-element"), ids.toString());
        assertTrue(ids.contains("top-level-elements-are-closed"), ids.toString());
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        assertTrue(Files.isRegularFile(markup), markup.toString());

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }
}
