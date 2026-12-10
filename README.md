# gUFO-MODS and MARCXML

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/mods#`. Turtle prefix `mods`. License [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/legalcode).

Edition in force: MODS 3.8 and MARCXML 1.2. The pinned MODS schema identifies itself as 16 September 2022, with notes of 10 November 2022 and 11 August 2023. The release announcement says 3.8 stays compatible with 3.7. The guidelines index is dated 7 November 2022, the introduction 21 November 2022, and the elements page 2 November 2022. The MARCXML schema change note is 21 May 2009. The design and overview pages are dated 2 February 2022. The architecture page is dated 30 December 2004. Pinned copies are in `references/`.

The spine imports gUFO and markup and declares no domain class. Domain classes are in `ontology/language.ttl`. `ontology/alignment.ttl` uses `markup:alignsWith` and does not import XML, XSD, XLink, or XSLT. `ontology/citations.ttl` records the cited editions and is not part of the reasoned module. The reference table is `docs/clause-map.md`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary.

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` checks the spine. `cq/language-cq.ttl` checks the language module. A negative is an inconsistency probe or an asserted `owl:disjointWith`. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `mods:specQuote` is declared and unused.

Event-B source is Camille text under `eventb/`. The closure document is `https://hiltonroscoe.com/ns/gufo/mods#language`. Three developments carry conversions the pinned pages state: MARC 2709 expressed as MARCXML, a MARCXML record recreated as MARC 2709, and MARCXML converted to MODS. Display order, a readable form, validation level, leader placeholders, field edits, and a round trip through MODS are rows in `eventb/behavior-coverage.ttl` and are not machines. The registry does not import the language module. Rodin saves are not committed.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

```
references/                    pinned edition (PDF files are gitignored)
ontology/foundational.ttl      Phase 1 spine. Imports gUFO and markup. No domain class
ontology/language.ttl          MODS and MARCXML classes
ontology/language-abox.ttl     publications, referenced works, one sample record
ontology/alignment.ttl         alignsWith only
ontology/citations.ttl         cited edition versus modeled edition
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one Coverage- entry per leaf
ontology/extracted-manifest.txt
ontology/provisions.tsv        empty: the pinned pages use no RFC 2119 keywords
cq/                            competency-question catalogs the gate executes
docs/clause-map.md
eventb/behavior-coverage.ttl   sentences considered for Event-B
eventb/to-marcxml/             MARC 2709 expressed as MARCXML
eventb/to-iso2709/             MARCXML recreated as MARC 2709
eventb/marcxml-to-mods/        MARCXML converted to MODS
```
