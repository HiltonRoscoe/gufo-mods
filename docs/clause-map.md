# Clause-to-phase map

MODS 3.8 and MARCXML 1.2.

The MODS schema pinned as `references/mods-3-8.xml` identifies itself as 16 September 2022, with notes of 10 November 2022 (`supplied` on name) and 11 August 2023 (a duplicate attribute group removed). The announcement says 3.8 stays compatible with 3.7. The guidelines index is dated 7 November 2022, the introduction 21 November 2022, and the elements page 2 November 2022. MARCXML schema version 1.2 has a change note of 21 May 2009. The design and overview pages are dated 2 February 2022. The architecture page is dated 30 December 2004.

Pinned copies are the files in `references/`. Per-element guideline pages are not pinned. Nested particles stay recorded on the alphabetical index.

Definitions in the Turtle are original wording. Specification text is not copied into comments.

## Reference decisions

Decided before the domain axioms in `ontology/language.ttl`.

| Construct | Relation | Where it is written |
|---|---|---|
| gUFO | Import | The spine, and therefore every module that imports the spine |
| markup | Import | The spine. Publication, formal language, and alignsWith stay there |
| XML 1.0 Fifth Edition, 26 November 2008 | Citation, not import, not subclass. Alignment of the element, the record, and the attribute | `ontology/citations.ttl`, `ontology/alignment.ttl` |
| XSD 1.1 Part 1 Structures, 5 April 2012 | Citation, not import | `ontology/citations.ttl` |
| XSD 1.1 Part 2 Datatypes, 5 April 2012 | Citation, not import | `ontology/citations.ttl` |
| XLink 1.1, 6 May 2010 | Citation, not import. Alignment of xlink:href | `ontology/citations.ttl`, `ontology/alignment.ttl` |
| XSLT 3.0, 8 June 2017 | Citation, not import. A stylesheet display is the event Display | `ontology/citations.ttl`, `ontology/language.ttl` |
| MARC 21 bibliographic format | Referenced publication, no class | `ontology/language-abox.ttl` |
| ISO 2709 | Referenced publication, no class. Directory lengths are not elements | `ontology/language-abox.ttl` |
| IANA Language Subtag Registry | Referenced publication, no class | `ontology/language-abox.ttl` |
| W3C NOTE-datetime | Referenced publication, no class | `ontology/language-abox.ttl` |
| METS | Referenced publication, an example host, not a requirement | `ontology/language-abox.ttl` |

The guidelines do not date those editions. The citation strings differ from the editions the other ontologies model, so none of those ontologies is imported.

## Modules

| Phase | Module | What it holds |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. No domain class |
| P2 | `ontology/language.ttl` | Languages, records, elements, attributes, events, closed token sets |
| P2 | `ontology/alignment.ttl` | alignsWith triples only |
| P2 | `ontology/citations.ttl` | Citation records. Not loaded by the reasoner |

## Leaves

Clause numbers are the file stem plus the extractor id. A repeated extractor id adds the parent id and, when that still repeats, an ordinal. Every leaf is P2. P1 has no leaves, so the spine gate does not look for domain terms.

| Clause | Heading | Status | Term or rationale |
|---|---|---|---|
| `marc21slim/document` | document | encoded | mods:MarcXmlLanguage, mods:MarcLeader, mods:MarcControlField, mods:MarcDataField, mods:MarcSubfield, mods:MarcRecordType, mods:FieldText |
| `marcxml-architecture/marc-xml-architecture` | MARC XML Architecture | encoded | mods:MetadataConversion, mods:Display, mods:SchemaValidation, mods:MarcXmlLanguage |
| `marcxml-design/marc-xml-design-considerations` | MARC XML Design Considerations | encoded | mods:MarcXmlLanguage, mods:MarcLeader, mods:MarcControlField, mods:MarcDataField, mods:MarcSubfield, mods:FieldText, mods:SchemaValidation, mods:MarcValidationLevel, mods:MetadataConversion, mods:Display |
| `marcxml-home/marcxml-architecture` | MARCXML Architecture | recorded | This homepage heading is a list of links to the design, architecture, and overview pages. Those pages carry MarcXmlLanguage, the field classes, and the conversion and validation events. A link list is not a second language. |
| `marcxml-home/marcxml-schema-documentation` | MARCXML Schema & Documentation | recorded | This heading points at schema documentation. The pinned schema is marc21slim.xml, encoded by MarcXmlLanguage, the field classes, FieldText, and MarcRecordType. A documentation index does not add a content model. |
| `marcxml-home/marcxml-example-documents` | MARCXML Example Documents | recorded | This heading points at sample records. A sample is an illustration of MarcXmlRecord. The samples are not pinned here and are not a second record class. |
| `marcxml-home/tools-utilities` | Tools & Utilities | recorded | This heading lists software tools. A tool is not a class of records. Conversion and validation are the events MetadataConversion and SchemaValidation, encoded from the design page. |
| `marcxml-home/marc-dtd-document-type-definition` | MARC DTD (Document Type Definition) | recorded | This heading names the MARC DTD. The ontology follows the pinned XML Schema, not the DTD. The DTD is an alternate grammar and is not a second formal language beside MarcXmlLanguage. |
| `marcxml-home/presentations` | Presentations | recorded | This heading lists talks. A talk is not a constraint on a record. The language those talks describe is MarcXmlLanguage, encoded from the design page and the schema. |
| `marcxml-home/related-xml-formats` | Related XML Formats | recorded | This heading names related XML formats, including MODS. MODS is ModsLanguage in this ontology. The other formats are not imported and are not subclasses of MarcXmlRecord. |
| `marcxml-home/marcxml-web-services-alpha` | MARCXML Web Services (Alpha) | recorded | This heading names an alpha web service. A service endpoint is not a class of records. The records the service would carry are MarcXmlRecord. |
| `marcxml-overview/marc-xml-uses-and-features` | MARC XML: Uses and Features | encoded | mods:MarcXmlLanguage |
| `mods-3-8-announcement/skip` | MODS 3.8 Schema Released | encoded | mods:ModsLanguage |
| `mods-3-8/document` | document | encoded | mods:ModsLanguage, mods:TopLevelElementType |
| `mods-attributes/search_button` | MODS Schema - Common Attributes | encoded | mods:ModsAttribute |
| `mods-attributes/lang/example` | Example | recorded | The heading Example under lang is an illustration of the construct defined by lang. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/xml:lang/example` | Example | recorded | The heading Example under xml:lang is an illustration of the construct defined by xml:lang. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/script/example` | Example | recorded | The heading Example under script is an illustration of the construct defined by script. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/transliteration/example` | Example | recorded | The heading Example under transliteration is an illustration of the construct defined by transliteration. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/examples` | Examples | recorded | The heading Examples under encoding is an illustration of the construct defined by encoding. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/point/example` | Example | recorded | The heading Example under point is an illustration of the construct defined by point. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/point/example#2` | Example | recorded | The heading Example under point is an illustration of the construct defined by point. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/keyDate/example` | Example | recorded | The heading Example under keyDate is an illustration of the construct defined by keyDate. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/qualifier/example` | Example | recorded | The heading Example under qualifier is an illustration of the construct defined by qualifier. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/calendar/example` | Example | recorded | The heading Example under calendar is an illustration of the construct defined by calendar. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/ID/example` | Example | recorded | The heading Example under ID is an illustration of the construct defined by ID. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/IDREF/example` | Example | recorded | The heading Example under IDREF is an illustration of the construct defined by IDREF. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/xlink:href/example` | Example | recorded | The heading Example under xlink:href is an illustration of the construct defined by xlink:href. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/altRepGroup` | altRepGroup | recorded | altRepGroup is a token that ties alternate representations of one value. Equality of that token across elements is a cross-element key. OWL 2 DL does not state that key. The mode is LinkingAttribute. |
| `mods-attributes/nameTitleGroup` | nameTitleGroup | recorded | nameTitleGroup is a token that ties a name to a title. Equality of that token across elements is a cross-element key. OWL 2 DL does not state that key. The mode is LinkingAttribute. |
| `mods-attributes/authority/example` | Example | recorded | The heading Example under authority is an illustration of the construct defined by authority. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/authorityURI/example` | Example | recorded | The heading Example under authorityURI is an illustration of the construct defined by authorityURI. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/valueURI/example` | Example | recorded | The heading Example under valueURI is an illustration of the construct defined by valueURI. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/displayLabel/example` | Example | recorded | The heading Example under displayLabel is an illustration of the construct defined by displayLabel. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/altFormat/example` | Example | recorded | The heading Example under altFormat and contentType is an illustration of the construct defined by altFormat and contentType. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/usage/example` | Example | recorded | The heading Example under usage is an illustration of the construct defined by usage. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/shareable/example` | Example | recorded | The heading Example under shareable is an illustration of the construct defined by shareable. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/supplied/example` | Example | recorded | The heading Example under supplied is an illustration of the construct defined by supplied. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-attributes/typeURI/example` | Example | recorded | The heading Example under typeURI is an illustration of the construct defined by typeURI. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-changes-3-8/skip` | Approved Changes MODS 3.8 (May 5th, 2022) | recorded | This page is the MODS 3.8 change log. The supplied attribute is the class SuppliedAttribute, encoded from the attributes page. The change log opens authority lists that used to be closed, which is why authority values are not an OWL enumeration. The log is not a second schema beside ModsLanguage. |
| `mods-elements/top_level2` | MODS Elements and Attributes | recorded | This heading is the page title for the element list. The twenty top-level element types are encoded from the following section as TopLevelElementType. The title adds no element. |
| `mods-elements/mods-guidelines-are-currently-being-updated-to-reflect-mods-3-8` | (MODS Guidelines are currently being updated to reflect MODS 3.8) | recorded | The opening says the list below follows schema order. Schema order is not display order. Display order is the event Display, encoded from the order-of-elements section. OWL 2 DL does not state a sequence of element names, so list order is not a subclass axiom. |
| `mods-elements/top-level-elements-in-mods` | Top-Level Elements in MODS | encoded | mods:TopLevelElementType |
| `mods-elements/alphalist` | Alphabetical Index of MODS Elements and Subelements | recorded | This heading is an alphabetical index of element names, including names below the top level. The twenty top-level types are the class TopLevelElementType. Nested particles are sequence, choice, and occurrence constraints, which OWL 2 DL does not state, and the per-element guideline pages are not pinned. |
| `mods-elements/list` | Common Attributes Used Throughout the MODS Schema | encoded | mods:ModsAttribute |
| `mods-home/graphic` | MODS News & Announcements | recorded | This heading is the MODS news list on the site homepage. The edition it announces is the publication mods38, which defines ModsLanguage. A news list is not a cardinality and not an element type. |
| `mods-introduction/skip_menu` | Introduction and Implementation | encoded | mods:ModsLanguage |
| `mods-introduction/xml_structures` | XML Structures | encoded | mods:ModsElement |
| `mods-introduction/cataloging-rules` | Cataloging Rules | recorded | Any set of cataloging rules may be used. The page names no one cataloging code, so no cataloging-rule class is declared. The record those rules describe is ModsRecord. |
| `mods-introduction/punctuation` | Punctuation | recorded | ISBD punctuation inside a value is kept and punctuation between elements is dropped. The ISBD text is not pinned. Which characters to keep is a character-level convention, and OWL 2 DL does not state that convention. A stylesheet that builds an ISBD display is the event Display. |
| `mods-introduction/examples` | EXAMPLES | recorded | The heading EXAMPLES under Punctuation is an illustration of the construct defined by Punctuation. The illustration is not a second class. The character data in the illustration stays in the pinned page. |
| `mods-introduction/isbd-based-display-after-xslt-transformation` | ISBD-based Display after XSLT transformation | recorded | This heading shows one stylesheet result. The result is an illustration of the event Display. The illustration is not a second display class, and the character data is not copied into the ontology. |
| `mods-introduction/relationship-between-mods-and-marc-21-elements` | Relationship between MODS and MARC 21 Elements | encoded | mods:MarcXmlLanguage |
| `mods-introduction/mapping-between-mods-and-marc` | Mapping between MODS and MARC | encoded | mods:MetadataConversion |
| `mods-introduction/order-of-elements` | Order of Elements | encoded | mods:Display |
| `mods-introduction/element-repeatability` | Element Repeatability | encoded | mods:ModsRecord |
| `mods-introduction/mods-record-identifier` | MODS Record Identifier | encoded | mods:recordInfo |
| `mods-introduction/root-elements` | Root Elements | encoded | mods:TopLevelElementType |
| `mods-introduction/mandatory-elements` | Mandatory Elements | encoded | mods:ModsRecord |
| `mods-userguide/search_button` | MODS 3.8 User Guidelines | recorded | This opening says the guidelines help create MODS records and read records converted from MARC 21. The language of those records is ModsLanguage, encoded from the introduction and the schema. This page adds no element, attribute, or cardinality. |
| `mods-userguide/contents` | Contents | recorded | This heading is a table of contents pointing at the introduction and the element list. Those pages encode ModsLanguage, TopLevelElementType, and ModsAttribute. A table of contents is not a content model. |

Competency questions are in `cq/language-cq.ttl`. A negative is an inconsistency probe or an asserted `owl:disjointWith`.
