package com.hiltonroscoe.gufo.xslt1020mapping;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.ReferenceAudit;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.rdf.model.Statement;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Phase 1. The spine declares no domain class.
 * The catalog {@code cq/foundational-cq.ttl} is the question list the gate runs.
 * A pinned edition in {@code references/} is re-extracted and compared with
 * {@code ontology/extracted-manifest.txt} and {@code ontology/provisions.tsv}.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xslt10#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String MODELED =
            "XSL Transformations (XSLT) Version 3.0, W3C Recommendation 8 June 2017";
    private static final List<String> FORBIDDEN = List.of(
            "https://hiltonroscoe.com/ns/gufo/xslt30#",
            "https://hiltonroscoe.com/ns/gufo/citation#",
            "https://hiltonroscoe.com/ns/gufo/coverage#",
            "https://hiltonroscoe.com/ns/gufo/xdm#",
            "https://hiltonroscoe.com/ns/gufo/xpath31#",
            "https://hiltonroscoe.com/ns/gufo/xpath10#",
            "https://hiltonroscoe.com/ns/gufo/xml#",
            "https://hiltonroscoe.com/ns/gufo/xmlns#");
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final ProvisionExtractor.Conformance CONFORMANCE =
            "iso".equals("w3c")
                    ? ProvisionExtractor.Conformance.ISO
                    : ProvisionExtractor.Conformance.RFC_2119;

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var spine = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        var reasoned = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/deltas.ttl"),
                ROOT.resolve("ontology/deltas-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"),
                ROOT.resolve("ontology/same-construct.ttl"));
        var recorded = new java.util.ArrayList<>(reasoned);
        recorded.add(ROOT.resolve("ontology/citations.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", recorded));
        assertEquals(0, domainClassCount(spine));
        assertEquals(13, domainClassCount(List.of(ROOT.resolve("ontology/deltas.ttl"))));

        for (Path file : reasoned) {
            var text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains("w3id.org"), file.toString());
            assertFalse(text.contains("https://hiltonroscoe.com/ns/gufo/eventb-coverage#"),
                    file + " names the Event-B coverage vocabulary");
            for (String iri : importsOf(file)) {
                for (String forbidden : FORBIDDEN) {
                    assertFalse(iri.equals(forbidden) || iri.startsWith(forbidden),
                            file + " imports " + iri);
                }
            }
        }
        String citations = Files.readString(ROOT.resolve("ontology/citations.ttl"), StandardCharsets.UTF_8);
        assertTrue(citations.contains(MODELED), citations);
        assertTrue(citations.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/citation#>"), citations);
        assertFalse(citations.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xslt30#>"), citations);
        String alignment = Files.readString(ROOT.resolve("ontology/alignment.ttl"), StandardCharsets.UTF_8);
        assertFalse(alignment.contains("alignsWith a "), alignment);
        assertFalse(Files.exists(ROOT.resolve("ontology/smoke-test.ttl")));

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(manifest, editionManifest(editions), "re-extracting the pinned edition changed the manifest");
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(provisions, provisionsTable(editions), "re-extracting the pinned edition changed the provisions");
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var catalog = ROOT.resolve("cq/foundational-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.contains("imports-gufo"), ids.toString());
        assertTrue(ids.contains("imports-markup"), ids.toString());
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        assertTrue(Files.isRegularFile(markup),
                "sibling ontology is required and was not found: " + markup);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var support = List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup));
        var editionViolations = ReferenceAudit.check(NS, recorded, support);
        assertTrue(editionViolations.isEmpty(), editionViolations.toString());

        var gate = new Gate(NS, reasoned, support, List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static List<String> importsOf(Path file) {
        Model model = ModelFactory.createDefaultModel();
        model.read(file.toUri().toString(), "TTL");
        var imports = new java.util.ArrayList<String>();
        for (Statement statement : model.listStatements(null, OWL.imports, (org.apache.jena.rdf.model.RDFNode) null).toList()) {
            if (statement.getObject().isURIResource()) {
                imports.add(statement.getObject().asResource().getURI());
            }
        }
        return imports;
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

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, CONFORMANCE);
        }
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
