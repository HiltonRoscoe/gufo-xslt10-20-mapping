# gUFO-XSLT 1.0 and 2.0 mapping

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xslt10#`. Turtle prefix `xslt10`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


Pinned editions:

- `references/REC-xslt-19991116.html` — XSL Transformations (XSLT) Version 1.0, W3C Recommendation 16 November 1999
- `references/REC-xslt20-20210330.html` — XSL Transformations (XSLT) Version 2.0 (Second Edition), W3C Recommendation 30 March 2021 (Amended by W3C)

The XSLT 3.0 modeled edition, read from that spine, is XSL Transformations (XSLT) Version 3.0, W3C Recommendation 8 June 2017. The strings differ, so the reasoned modules do not import that ontology. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `gufo-harness-html` is already a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `xslt10:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/                    pinned edition (PDF files are gitignored)
ontology/foundational.ttl      spine. Imports gUFO and markup. No domain class
ontology/foundational-abox.ttl spine examples, empty
ontology/deltas.ttl            local classes whose 3.0 axiom is false
ontology/deltas-abox.ttl       one example of each local class
ontology/alignment.ttl         markup:alignsWith, not redeclared
ontology/same-construct.ttl    3.0 IRIs used where no owner axiom is false
ontology/citations.ttl         edition records, not reasoned
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of the pinned recommendations
ontology/provisions.tsv        requirement rows from that extraction
cq/                            competency-question catalogs the gate executes
eventb/                        Camille text and the Event-B coverage registry
docs/clause-map.md             clause to phase map, written before any class
tests are under src/test/java
skills/ontology-inconsistency-triage/
ci/gate.ps1
```

## Event-B

Three developments sit under `eventb/`. `version-mode` is clause 1.0-2.2: version 1.0 leaves the mode plain, and any other version leaves it forwards. `stylesheet-assembly` is clause 2.0-2.3: a pending stylesheet is assembled. `invocation` is the same clause and the same transformation event, with a different after-state: a pending invocation starts or fails. The registry is `eventb/coverage.ttl`. It imports only `https://hiltonroscoe.com/ns/gufo/eventb-coverage#`. The reasoned modules do not name that vocabulary.

The other behavioral sentences stay recorded or in the OWL modules. A result tree, an XPath value, a data-model sequence, or a QName is recorded because the ontology that declares that class is not imported. A shape, a classification, a conflict with a disjointness axiom, and an implementation-defined choice stay out of the machines. Clauses addressed only by the XSLT 3.0 ontology are recorded for the same reason: this mapping does not import it, and the pinned editions define no package. `gufo-markup` stays unrefined; this mapping does not add a machine for it.

The Rodin job is not a required check. Camille text is the source. A Rodin save is not committed.

Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
