package com.hiltonroscoe.gufo.mods;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Resource;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Citation records stay out of the reasoned module.
 * A cited edition that differs from the modeled edition is not an import.
 */
class CitationsTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String CIT = "https://hiltonroscoe.com/ns/gufo/citation#";

    @Test
    void citationsRecordADifferentEditionAndDoNotImportIt() throws Exception {
        Path file = ROOT.resolve("ontology/citations.ttl");
        String text = Files.readString(file, StandardCharsets.UTF_8);
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml#"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xsdstr#"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xsddt#"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xlink#"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xslt30#"));
        Model model = ModelFactory.createDefaultModel();
        model.read(file.toUri().toString(), "TTL");
        var cited = model.createProperty(CIT + "citedEdition");
        var modeledBy = model.createProperty(CIT + "modeledBy");
        var modeledEdition = model.createProperty(CIT + "modeledEdition");
        int records = 0;
        var it = model.listStatements(null, cited, (String) null);
        while (it.hasNext()) {
            var statement = it.next();
            Resource publication = statement.getSubject();
            String citedText = statement.getString();
            assertTrue(publication.hasProperty(modeledBy), publication.toString());
            Resource ontology = publication.getProperty(modeledBy).getResource();
            assertTrue(ontology.hasProperty(modeledEdition), ontology.toString());
            String modeledText = ontology.getProperty(modeledEdition).getString();
            assertNotEquals(citedText, modeledText);
            records++;
        }
        assertEquals(5, records);
        try (var walk = Files.walk(ROOT.resolve("ontology"))) {
            walk.filter(path -> path.toString().endsWith(".ttl")).forEach(path -> {
                try {
                    String body = Files.readString(path, StandardCharsets.UTF_8);
                    assertFalse(body.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml#"), path.toString());
                    assertFalse(body.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xlink#"), path.toString());
                    assertFalse(body.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xslt30#"), path.toString());
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            });
        }
    }
}
