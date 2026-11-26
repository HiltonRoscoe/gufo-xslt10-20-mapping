# Clause map: XSLT 1.0 and XSLT 2.0 Second Edition onto XSLT 3.0

This repository is a mapping. It is not a second XSLT language. It owns no citation-graph IRIs. It does not re-own the XSLT 3.0 classes.

The modeled edition is read from the gUFO-XSLT 3.0 spine at `fb3db86aef7b8f7ea6243ddba17ce00bbc6c8b53`:

`XSL Transformations (XSLT) Version 3.0, W3C Recommendation 8 June 2017`

Pins:

| Document | File | Bibliographic entry |
|---|---|---|
| XSLT 1.0 | `references/REC-xslt-19991116.html` | XSL Transformations (XSLT) Version 1.0, W3C Recommendation 16 November 1999 |
| XSLT 2.0 Second Edition | `references/REC-xslt20-20210330.html` | XSL Transformations (XSLT) Version 2.0 (Second Edition), W3C Recommendation 30 March 2021 (Amended by W3C) |

The status line of the Second Edition file adds "(Amended by W3C)". The recommendation date on that file is 30 March 2021. The first edition of 23 January 2007 is not the pin.

Strings match only for the same document, edition, and date. Neither cited entry equals the modeled edition. Neither is an implementation-defined alternative. Same edition would be an import only when no owner axiom is false. These editions fail that test, so the reasoned modules do not import `https://hiltonroscoe.com/ns/gufo/xslt30#` and do not subclass a 3.0 class.

`markup:alignsWith` is the alignment property declared in markup. This repository does not redeclare it.

## Incorporated documents

| Cited entry | Modeled edition on the owner, from the XSLT 3.0 pin | Row |
|---|---|---|
| Extensible Markup Language (XML) 1.0, W3C Recommendation 10 February 1998 (XSLT 1.0 bibliography, `REC-xml-19980210`) | XML 1.0 Fifth Edition, 26 November 2008 | Strings differ. Not an import. |
| Extensible Markup Language (XML) 1.0 (Fifth Edition), 26 November 2008 (XSLT 2.0 bibliography) | XML 1.0 Fifth Edition, 26 November 2008 | The document and date are that edition. The strings are not identical, so this mapping does not import `https://hiltonroscoe.com/ns/gufo/xml#`. No XML class is declared. |
| Namespaces in XML, W3C Recommendation 14 January 1999 (XSLT 1.0 bibliography, `REC-xml-names`) | Namespaces in XML 1.0 Third Edition, 8 December 2009 | Strings differ. Not an import. |
| Namespaces in XML 1.0 (Second Edition), 16 August 2006 (XSLT 2.0 bibliography) | Namespaces in XML 1.0 Third Edition, 8 December 2009 | Strings differ. Not an import. |
| XML Path Language (XPath) Version 1.0, W3C Recommendation 16 November 1999 | XPath 1.0, 16 November 1999 | Strings differ. Not an import. No expression class is declared. |
| XML Path Language (XPath) 2.0 (Second Edition), 14 December 2010 | No XPath 2.0 ontology is in the pins | Citation only. Not an import. |
| XQuery 1.0 and XPath 2.0 Data Model (XDM) (Second Edition), 14 December 2010 | XQuery and XPath Data Model 3.1, 21 March 2017 | Strings differ. Not an import. |

The spine imports `http://purl.org/nemo/gufo#` and `https://hiltonroscoe.com/ns/gufo/markup#`. It does not import the citation vocabulary, the coverage vocabulary, XSLT 3.0, XDM, XPath, XML, or Namespaces.

## Deltas

A 1.0 or 2.0 construct uses the 3.0 IRI when it is the same class and no 3.0 owner axiom is false. Where an older axiom is false of the 3.0 class, the class is new, in this namespace, and `markup:alignsWith` names the axiom. No clause was left unnamed.

| Leaf | Construct | Row | Axiom |
|---|---|---|---|
| `1.0-1` | XSLT 1.0 language, section 1 | New class `xslt10:Xslt10Language`, aligns with `xslt30:Xslt30Language` | `xslt30:Xslt30Language` is defined as the language of the recommendation of 8 June 2017, and the owner states that this class is not the 1999 language. That definition is false of the language of 16 November 1999. |
| `1.0-1-tree` | Transformation of one source tree into one result tree, section 1 | New class `xslt10:Xslt10Transformation`, aligns with `xslt30:Transformation` | `xslt30:hasStylesheet` ranges over `xslt30:Stylesheet`, defined as one top-level package plus the library packages reached from it. Section 2.2's stylesheet is not a package. `xslt30:hasPrincipalSource` ranges over `xdm:DocumentNode`. The source in section 1 is one tree in the data model of section 3, not an XDM document node. `xslt30:hasPrincipalResult` ranges over `xdm:Sequence`; the owner states that a result tree is a document node and therefore a sequence, so that range is not the false axiom. |
| `1.0-2.2` | Stylesheet element | New class `xslt10:Xslt10Stylesheet`, aligns with `xslt30:Stylesheet` | `xslt30:Stylesheet` is one top-level package plus library packages, and `xslt30:hasTopLevelPackage` ranges over `xslt30:Package`. Section 2.2 is an `xsl:stylesheet` or `xsl:transform` element. `xslt30:StylesheetModule` is a subclass of `xdm:ElementNode`, which is false of a node in the section 3 data model, so the 3.0 module IRI is not used either. |
| `1.0-2.6.2` | Stylesheet import | New class `xslt10:Xslt10Import`, aligns with `xslt30:Import` | The precedence rule matches `xslt30:Import`: definitions in the importing stylesheet take precedence. `xslt30:Declaration` is a subclass of `xdm:ElementNode`. That subclass is false of an `xsl:import` element in the section 3 data model. |
| `1.0-7.6.2` | Attribute value template | New class `xslt10:Xslt10AttributeValueTemplate`, aligns with `xslt30:AttributeValueTemplate` | The owner states that the expression inside a variable part of `xslt30:ValueTemplate` is `xpath31:Expression`. Section 7.6.2 evaluates an XPath expression and converts it with the `string` function. Section 4 uses the XPath of 16 November 1999. |
| `1.0-11.1` | Variable bound to a result tree fragment or an XPath 1.0 type | New class `xslt10:Xslt10Variable`, aligns with `xslt30:Variable` | `xslt30:Variable` binds a name to one sequence, and `xslt30:bindsSequence` ranges over `xdm:Sequence`. Section 11.1 binds a result tree fragment or a string, number, boolean, or node-set. `xslt30:Declaration` subclass of `xdm:ElementNode` is also false of the element. |
| `1.0-15` | Fallback | New class `xslt10:Xslt10Fallback`, aligns with `xslt30:Fallback` | `xslt30:Instruction` is a subclass of `xdm:ElementNode`, and `xslt30:Fallback` is that instruction. The owner states that the result is an XDM sequence or an XDM node. Section 15 instantiates a template. The element is a node of the section 3 data model, not an XDM element node. |
| `2.0-1.1` | XSLT 2.0 language | New class `xslt10:Xslt20Language`, aligns with `xslt30:Xslt30Language` | The same definition, the language of 8 June 2017, is false of the XSLT 2.0 language. The owner states that the class is not the 2007 language. The pinned document is the Second Edition of 30 March 2021, which states that 2.0 language. |
| `2.0-2.3` | Initiating a transformation | New class `xslt10:Xslt20Transformation`, aligns with `xslt30:Transformation` | Section 2.3 assembles the stylesheet by expanding `xsl:import` and `xsl:include` from a principal module. `xslt30:hasStylesheet` ranges over `xslt30:Stylesheet`, the package assembly. That range is false of this event. Section 2.3 does allow an empty initial context and secondary results exist in this edition, so the result-tree-only axiom is not claimed here. |
| `2.0-3` | Stylesheet as one or more modules | New class `xslt10:Xslt20Stylesheet`, aligns with `xslt30:Stylesheet` | Section 3 defines a stylesheet as one or more stylesheet modules. `xslt30:Stylesheet` is one top-level package plus library packages, and `xslt30:hasTopLevelPackage` ranges over `xslt30:Package`. The pinned Second Edition has no `xsl:package`. |
| `2.0-3.6` | Standard stylesheet module | Use `xslt30:StandardStylesheetModule` | No owner axiom is false. The definition is a module whose element is `xsl:stylesheet` or `xsl:transform`. Section 3 represents a module by an XDM element node. The owner states that the node has a name and may have children, and that this is not false. |
| `2.0-3.10.3` | Stylesheet import | Use `xslt30:Import` | No owner axiom is false. The importing module's declarations take precedence, which is a lower import precedence on the imported module. The element belongs to a module represented by an XDM element node. |
| `2.0-5.6` | Attribute value template | New class `xslt10:Xslt20AttributeValueTemplate`, aligns with `xslt30:AttributeValueTemplate` | The owner states that the variable part is `xpath31:Expression`. Section 5.6 uses an XPath expression of this recommendation, which cites XPath 2.0 Second Edition of 14 December 2010. |
| `2.0-9.1` | Variable bound to a sequence of nodes and atomic values | New class `xslt10:Xslt20Variable`, aligns with `xslt30:Variable` | `xslt30:bindsSequence` ranges over `xdm:Sequence`, and the class comment says the bound value is an XDM sequence. `xdm:Item` is a node, a function item, or an atomic value, and `xdm:Sequence` may hold a function item. Section 9 defines the value as a sequence of nodes and atomic values under the XDM Second Edition of 14 December 2010. That range is false. Not a subclass of `xslt30:Variable`, `xdm:ElementNode`, or `xdm:Sequence`. `xslt10:Xslt10Variable` is a different binding and is not reused. |
| `2.0-18.2.3` | Fallback | New class `xslt10:Xslt20Fallback`, aligns with `xslt30:Fallback` | The owner comment says the result is an XDM sequence or an XDM node. That sequence is the 3.1 sequence, which may hold a function item. Section 18.2.3 returns a sequence-constructor result or an empty sequence, and section 9 limits that value to nodes and atomic values. Not a subclass of `xslt30:Fallback`, `xslt30:Instruction`, or `xdm:ElementNode`. `xslt10:Xslt10Fallback` is not reused. |
| `3.0-3.5` | Package | Recorded. No local class | Only a 3.0 construct. `xslt30:Package` is the owner. XSLT 1.0 and the Second Edition of 30 March 2021 define no package. There is no older delta. This mapping does not re-own the class. |

No classifying class is declared. No local classifies property is declared.
