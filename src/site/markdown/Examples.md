Examples
========

Comparing two versions of the guava library
-------------------------------------------

In the following you see some of the differences between the versions 18.0 and 19.0 of Google's guava library.
The differences between the two Java APIs are also printed on the command line for a quick overview.
Please note that binary incompatible changes are flagged with an exclamation mark (!) while source incompatible changes
are marked with a trailing star (*).

```bash
**** MODIFIED INTERFACE: PUBLIC ABSTRACT com.google.common.collect.RangeMap  (not serializable)
	+++* NEW METHOD: PUBLIC(+) ABSTRACT(+) java.util.Map asDescendingMapOfRanges()
**** MODIFIED INTERFACE: PUBLIC ABSTRACT com.google.common.collect.RangeSet  (not serializable)
	+++* NEW METHOD: PUBLIC(+) ABSTRACT(+) java.util.Set asDescendingSetOfRanges()
***! MODIFIED CLASS: com.google.common.collect.RegularImmutableBiMap  (type of field has changed)
	***  MODIFIED FIELD: PRIVATE FINAL java.util.Map$Entry[] (<- com.google.common.collect.ImmutableMapEntry[]) entries
	+++  NEW FIELD: STATIC(+) FINAL(+) com.google.common.collect.RegularImmutableBiMap EMPTY
	---! REMOVED CONSTRUCTOR: RegularImmutableBiMap(java.util.Map$Entry[])
	---! REMOVED CONSTRUCTOR: RegularImmutableBiMap(int, com.google.common.collect.ImmutableMapEntry$TerminalEntry[])
	---! REMOVED CONSTRUCTOR: RegularImmutableBiMap(com.google.common.collect.ImmutableMapEntry$TerminalEntry[])
	+++  NEW CONSTRUCTOR: PRIVATE(+) RegularImmutableBiMap(com.google.common.collect.ImmutableMapEntry[], com.google.common.collect.ImmutableMapEntry[], java.util.Map$Entry[], int, int)
	+++  NEW METHOD: PRIVATE(+) STATIC(+) void checkNoConflictInValueBucket(java.lang.Object, java.util.Map$Entry, com.google.common.collect.ImmutableMapEntry)
	---  REMOVED METHOD: PRIVATE(-) STATIC(-) com.google.common.collect.ImmutableMapEntry[] createEntryArray(int)
	+++  NEW METHOD: STATIC(+) com.google.common.collect.RegularImmutableBiMap fromEntries(java.util.Map$Entry[])
	+++  NEW METHOD: STATIC(+) com.google.common.collect.RegularImmutableBiMap fromEntryArray(int, java.util.Map$Entry[])
	+++  NEW METHOD: PUBLIC(+) int hashCode()
	+++  NEW METHOD: boolean isHashCodeFast()
...
```

Optionally japicmp can also create an HTML report.
An example for such a report can be found [here](http://htmlpreview.github.io/?https://github.com/siom79/japicmp/blob/master/doc/japicmp_guava.html).
The report is a single, self-contained HTML page. It starts with a summary: the semantic versioning verdict and the number
of binary incompatible, source incompatible, serialization incompatible and compatible changes. Each number links to the
first change of its kind. Below the summary you can search for classes, methods, fields and compatibility changes, and
filter for breaking, new, removed or modified changes:

<img src="https://raw.github.com/siom79/japicmp/master/doc/japicmp_guava.png" alt="HTML Report"></img>

Every class can be expanded. Its changes are grouped (class, type hierarchy, serialization, annotations, fields,
constructors and methods) and each change is shown as a signature diff: removed parts are struck through, new parts are
underlined. Every change has its own anchor (`#`), so you can link directly to it:

<img src="https://raw.github.com/siom79/japicmp/master/doc/japicmp_guava_details.png" alt="HTML Report: details of a class"></img>

The report uses a light theme in which all texts have a contrast ratio of at least 7:1 (WCAG AAA):

<img src="https://raw.github.com/siom79/japicmp/master/doc/japicmp_guava_light.png" alt="HTML Report with the light theme"></img>

The button in the upper right corner switches between the light theme and a dark theme in the colors of the
[japicmp website](https://www.japicmp.de). The browser remembers this choice. Without a choice, the report follows the
operating system: it is dark if the system prefers a dark color scheme, and always light if the system is set to
increase the contrast. A printout is always light.

To make the dark theme the default of your reports, pass the stylesheet
[japicmp-dark.css](https://github.com/siom79/japicmp/blob/master/doc/japicmp-dark.css) with `--html-stylesheet`
(Maven: `<htmlStylesheet>`). The example report above is generated this way:

```
java -jar japicmp.jar -o guava-18.0.jar -n guava-19.0.jar --old-classpath jsr305-3.0.2.jar --new-classpath jsr305-3.0.2.jar \
	--only-modified --report-only-filename --reproducible-report --html-file japicmp_guava.html --html-stylesheet japicmp-dark.css
```

The report is complete without JavaScript; the script only adds the search, the filters, the expand/collapse buttons
and the theme switch.

### Old HTML report

The HTML report of japicmp 0.27.0 and earlier is still available. It can be written in addition to the new report
with the option `--html-file-old <file>` of the [command line tool](CliTool.html), the attribute `htmlOutputFileOld`
of the [Ant task](AntTask.html) or the parameter `<htmlOutputOld>true</htmlOutputOld>` of the
[Maven plugin](MavenPlugin.html). Please note that a stylesheet given with `--html-stylesheet` replaces the built-in
styles of the old report, while it is appended to the built-in styles of the new report.
An example of the old report can be found [here](http://htmlpreview.github.io/?https://github.com/siom79/japicmp/blob/master/doc/japicmp_guava_old.html):

<img src="https://raw.github.com/siom79/japicmp/master/doc/japicmp_guava_old.png" alt="Old HTML Report"></img>

At your preference, japicmp can generate a [Markdown](https://www.markdownguide.org/) report.
You can see an example [here](https://github.com/siom79/japicmp/blob/master/doc/japicmp_guava.md).

![Markdown Report](https://raw.github.com/siom79/japicmp/master/doc/japicmp_guava_markdown.png)

You can also let japicmp create an XML report like the following one:

```xml
<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<japicmp xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" accessModifier="PRIVATE" creationTimestamp="2016-02-19T14:36:10.066+0100" ignoreMissingClasses="false" newJar="C:\MCP-IDE\repository\com\google\guava\guava\19.0\guava-19.0.jar" oldJar="C:\MCP-IDE\repository\com\google\guava\guava\18.0\guava-18.0.jar" onlyBinaryIncompatibleModifications="false" onlyModifications="true" packagesExclude="n.a." packagesInclude="all" semanticVersioning="1.0.0" title="JApiCmp-Report" xsi:noNamespaceSchemaLocation="japicmp.xsd">
    <classes>
        <class binaryCompatible="false" changeStatus="MODIFIED" fullyQualifiedName="com.google.common.base.CharMatcher" javaObjectSerializationCompatible="NOT_SERIALIZABLE" javaObjectSerializationCompatibleAsString="not serializable" sourceCompatible="false">
            <annotations/>
            <attributes>
                <attribute changeStatus="UNCHANGED" newValue="NON_SYNTHETIC" oldValue="NON_SYNTHETIC"/>
            </attributes>
            <classType changeStatus="UNCHANGED" newType="CLASS" oldType="CLASS"/>
            <compatibilityChanges/>
            <constructors>
                <constructor binaryCompatible="false" changeStatus="REMOVED" name="CharMatcher" newLineNumber="n.a." oldLineNumber="600" sourceCompatible="false">
                    <annotations/>
                    <attributes>
                        <attribute changeStatus="REMOVED" newValue="n.a." oldValue="NON_SYNTHETIC"/>
                    </attributes>
                    <compatibilityChanges>
                        <compatibilityChange>CONSTRUCTOR_REMOVED</compatibilityChange>
                    </compatibilityChanges>
                    <modifiers>
                        <modifier changeStatus="REMOVED" newValue="n.a." oldValue="NON_FINAL"/>
                        <modifier changeStatus="REMOVED" newValue="n.a." oldValue="NON_STATIC"/>
                        <modifier changeStatus="REMOVED" newValue="n.a." oldValue="PACKAGE_PROTECTED"/>
                        <modifier changeStatus="REMOVED" newValue="n.a." oldValue="NON_ABSTRACT"/>
                        <modifier changeStatus="REMOVED" newValue="n.a." oldValue="NON_BRIDGE"/>
                        <modifier changeStatus="REMOVED" newValue="n.a." oldValue="NON_SYNTHETIC"/>
                    </modifiers>
                    <parameters>
                        <parameter type="java.lang.String"/>
                    </parameters>
                </constructor>
            </constructors>
			...
```

Tracking changes of an XML document marshalled with JAXB
--------------------------------------------------------

The following output shows the changes of a model class with some JAXB bindings:

```bash
***  MODIFIED CLASS: PUBLIC japicmp.test.jaxb.SimpleDocument
	***  MODIFIED METHOD: PUBLIC java.lang.String getTitle()
		---  REMOVED ANNOTATION: javax.xml.bind.annotation.XmlAttribute
		+++  NEW ANNOTATION: javax.xml.bind.annotation.XmlElement
	***  MODIFIED METHOD: PUBLIC java.lang.String getAuthor()
		---  REMOVED ANNOTATION: javax.xml.bind.annotation.XmlAttribute
		+++  NEW ANNOTATION: javax.xml.bind.annotation.XmlElement
	***  MODIFIED ANNOTATION: javax.xml.bind.annotation.XmlRootElement
		***  MODIFIED ELEMENT: name=document (<- simpleDocument)
```

As can bee seen from the output above, the XML attributes title and author have changed to an XML element. The name of the XML root element has also changed from "simpleDocument" to "document".
