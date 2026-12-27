Versions
========

The following versions of japicmp are available:

1.1.0 (2026-12-27)
-------------------
* New compatibility change ANNOTATION_ELEMENT_DEFAULT_REMOVED: removing the default value of an annotation element is now reported as source incompatible [#547](https://github.com/siom79/japicmp/issues/547)
* New compatibility changes ANNOTATION_ELEMENT_DEFAULT_ADDED and ANNOTATION_ELEMENT_DEFAULT_CHANGED: adding or changing the default value of an annotation element is now reported as compatible change [#546](https://github.com/siom79/japicmp/pull/546)
* New annotation elements with a default value are no longer reported as METHOD_ABSTRACT_ADDED_TO_CLASS [#249](https://github.com/siom79/japicmp/issues/249)
* maven plugin now logs the automatically resolved old version and reports exceptions that occur while resolving it [#542](https://github.com/siom79/japicmp/issues/542)
* maven plugin now reports the resolved version of the old artifact instead of guessing it from the file name, e.g. the timestamped version for snapshots [#548](https://github.com/siom79/japicmp/pull/548)

1.0.0 (2026-12-17)
-------------------
* New modern HTML report with light and dark theme; the pre-0.28 report remains available via `--html-file-old` (CLI) or `htmlOutputOld` (Maven plugin) [#544](https://github.com/siom79/japicmp/pull/544)
* Fixed dependabot alerts [#539](https://github.com/siom79/japicmp/pull/539)

0.28.0 (2026-11-27)
-------------------
* maven plugin now supports automatic resolution of separate old/new classpaths [#536](https://github.com/siom79/japicmp/pull/536)
* one single release action [#537](https://github.com/siom79/japicmp/pull/537)

0.27.0 (2026-11-04)
-------------------
* japicmp now detects added type bounds on generics, new super interfaces of interfaces, and changes to the native modifier on methods [#534](https://github.com/siom79/japicmp/pull/534)

0.26.5 (2026-10-16)
-------------------
* Reproducible reports [#531](https://github.com/siom79/japicmp/issues/531)

0.26.3 (2026-10-03)
-------------------
* Filter classes modified by hidden members [#529](https://github.com/siom79/japicmp/pull/529)

0.26.2 (2026-09-03)
-------------------
* Fix false CLASS_NOW_NOT_EXTENDABLE for added private constructors [#527](https://github.com/siom79/japicmp/issues/527)

0.26.1 (2026-05-27)
-------------------
* New change METHOD_RETURN_TYPE_COVARIANT_CHANGED [#522](https://github.com/siom79/japicmp/issues/522)

0.26.0 (2026-05-21)
-------------------
* No NPE when using Markdown-Processsor with byte-based archive [#516](https://github.com/siom79/japicmp/issues/516)

0.25.7 (2026-05-07)
-------------------
* Report incompatiblity in case a class changes from implementing a generic interface with raw types to concrete type parameters [#507](https://github.com/siom79/japicmp/issues/507)

0.25.6 (2026-04-16)
-------------------
* No NPE in case of Maven artifacts without file [#504](https://github.com/siom79/japicmp/issues/504)

0.25.5 (2026-04-09)
-------------------
* getAnnotations() no longer returns empty list in case of removed members [#497](https://github.com/siom79/japicmp/issues/497)

0.25.4 (2026-01-12)
-------------------
* Modified getCompileArtifacts() to use reactor to resolve project artifact. [#491](https://github.com/siom79/japicmp/issues/491)

0.25.3 (2026-01-11)
-------------------
* Restored adding the project artifact to compiled artifacts [#484](https://github.com/siom79/japicmp/issues/484)

0.25.2 (2026-01-08)
-------------------
* Modified resolveDependencyToFile() to always use the reactor to resolve artifacts. [#480](https://github.com/siom79/japicmp/issues/480)

0.25.1 (2025-12-20)
-------------------
* Fix default values for Maven configuration parameters [#474](https://github.com/siom79/japicmp/issues/474)
* Upgrade maven site skin to latest version. [#475](https://github.com/siom79/japicmp/issues/475)

0.25.0 (2025-11-23)
-------------------
* Add support for guessing version numbers to CLI invocations. [#467](https://github.com/siom79/japicmp/issues/467)
* Plugin refactoring. [#450](https://github.com/siom79/japicmp/issues/450)

0.24.2 (2025-10-12)
-------------------
* Include template parameters in hasSameParameter-Check for implemented methods. [#438](https://github.com/siom79/japicmp/issues/438)
* Do not bind helpmojo to phase. [#439](https://github.com/siom79/japicmp/issues/439)

0.24.1 (2025-10-05)
-------------------
* CompatibilityChanges.hasToBeEvaluated() includes accessModifier and synthetic filter [#426](https://github.com/siom79/japicmp/issues/426)

0.24.0 (2025-10-03)
-------------------
* Replaced CLASS_NOW_FINAL with CLASS_NOW_NOT_EXTENDABLE [#426](https://github.com/siom79/japicmp/issues/426)

0.23.1 (2025-01-09)
-------------------
* No NPE on `MarkdownTable.calculateMaxWidth`. [#412](https://github.com/siom79/japicmp/issues/412)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.23.1).

0.23.0 (2024-08-20)
-------------------
* New option --markdown to generate a Markdown report. [#404](https://github.com/siom79/japicmp/issues/404)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.23.0).

0.22.0 (2024-07-21)
-------------------
* New option --report-only-summary to make reports less verbose. [#398](https://github.com/siom79/japicmp/issues/398)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.22.0).

0.21.2 (2024-05-03)
-------------------
* Break build if return type of method changed incompatible. [#397](https://github.com/siom79/japicmp/issues/397)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.21.2).

0.21.1 (2024-04-24)
-------------------
* No StackOverflowException in case an annotation's element is annotated with the annotation itself. [#395](https://github.com/siom79/japicmp/issues/395)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.21.1).

0.21.0 (2024-04-22)
-------------------
* New compatibility changes: ANNOTATION_ADDED, ANNOTATION_MODIFIED, ANNOTATION_MODIFIED_INCOMPATIBLE, ANNOTATION_REMOVED. [#385](https://github.com/siom79/japicmp/issues/385)
* In case of method with array (byte[]) and varargs array (byte[]...) parameter, methods are matched correctly. [#393](https://github.com/siom79/japicmp/issues/393)
* AnnotationClassFilter no longer uses ctClass.getClassFile().getAttributes() as this may throw a RuntimeException when CtClass is frozen. [#394](https://github.com/siom79/japicmp/issues/394)
* javassist 3.30.2-GA

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.21.0).

0.20.0 (2024-03-06)
-------------------
* HTML is generated by new class HtmlOutputGenerator instead through XMLOutputGenerator and XSLT. [#390](https://github.com/siom79/japicmp/issues/390)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.20.0).

0.19.1 (2024-03-03)
-------------------
* The attribute type in JApiCompatibilityChange should have a @XmlAttribute annotation. [#387](https://github.com/siom79/japicmp/issues/387)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.19.1).

0.19.0 (2024-03-03)
-------------------
* List of compatibilityChanges is no longer an enum but an instance of JApiCompatibilityChange to reflect that METHOD_RETURN_TYPE_CHANGED is not incompatible in case the method's visibility increased [#384](https://github.com/siom79/japicmp/issues/384)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.19.0).

0.18.5 (2024-02-18)
-------------------
* JApiCmpArchive accepts byte array. [#377](https://github.com/siom79/japicmp/issues/377)
* Add CLASS_GENERIC_TEMPLATE_CHANGED only if change status of generic template is MODIFIED. [#368](https://github.com/siom79/japicmp/issues/368)
* Take `volatile` modifier into account. [#378](https://github.com/siom79/japicmp/issues/378)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.18.5).

0.18.4 (2024-02-15)
-------------------
* Do not mark class as changed in case of synthetic members [#375](https://github.com/siom79/japicmp/issues/375)
* Make classes implement JApiHasChangeStatus if they already do. [#373](https://github.com/siom79/japicmp/issues/373)
* Take transient modifier into account. [#372](https://github.com/siom79/japicmp/issues/372)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.18.4).

0.18.3 (2023-11-03)
-------------------
* skip-Tag in plugin configuration and -Djapicmp.skip work [#366](https://github.com/siom79/japicmp/issues/366)
* Do not report any incompatibilities if class becomes public. [#365](https://github.com/siom79/japicmp/issues/365)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.18.3).

0.18.2 (2023-10-18)
-------------------
* Upgrade to groovy 4.0.15 [#364](https://github.com/siom79/japicmp/issues/364)
* correct name of package_protected in documentation [#365](https://github.com/siom79/japicmp/issues/365)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.18.2).

0.18.1 (2023-09-29)
-------------------
* METHOD_NON_STATIC_IN_INTERFACE_NOW_STATIC not source and binary incompatible [#363](https://github.com/siom79/japicmp/issues/363)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.18.1).

0.18.0 (2023-09-22)
-------------------
* added METHOD_NEW_STATIC_ADDED_TO_INTERFACE, METHOD_NON_STATIC_IN_INTERFACE_NOW_STATIC and METHOD_STATIC_IN_INTERFACE_NO_LONGER_STATIC. [#289](https://github.com/siom79/japicmp/issues/289)
* htmlTitle is used as title for maven report. [#362](https://github.com/siom79/japicmp/issues/362)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.18.0).

0.17.3 (2023-09-02)
-------------------
* METHOD_NEW_DEFAULT is now binary and source compatible. [#289](https://github.com/siom79/japicmp/issues/289)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.17.3).

0.17.2 (2023-03-01)
-------------------
* Less warnings in maven build. [#358](https://github.com/siom79/japicmp/pull/358)
* No warning in maven 3.9.1 due to unused parameter. [#357](https://github.com/siom79/japicmp/pull/357)

0.17.1 (2022-11-16)
-------------------
* Added new compatibility check METHOD_MOVED_TO_SUPERCLASS. [#350](https://github.com/siom79/japicmp/issues/350)
* No IllegalStateException when method is removed from sub and super class. [#349](https://github.com/siom79/japicmp/issues/349)

0.17.0 (2022-11-16)
-------------------
* Support for generic type information in class files. [#337](https://github.com/siom79/japicmp/issues/337)
* Check implemented interfaces for default methods of super interface. [#343](https://github.com/siom79/japicmp/issues/343)
* Detect methods moved to super class with added final. [#344](https://github.com/siom79/japicmp/issues/344)

0.16.0 (2022-08-30)
-------------------
* Detect method varargs changes (METHOD_NOW_VARARGS, METHOD_NO_LONGER_VARARGS). [#331](https://github.com/siom79/japicmp/issues/331)
* Constructors are now also reported in case of changes of checked exceptions. [#332](https://github.com/siom79/japicmp/issues/332)
* Reduced the maximum memory requirement of the JarArchiveComparator. [#333](https://github.com/siom79/japicmp/issues/333)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.16.0).

0.15.7 (2022-02-27)
-------------------
* Do not report new methods in super-interface of interface as METHOD_ABSTRACT_ADDED_IN_IMPLEMENTED_INTERFACE. [#281](https://github.com/siom79/japicmp/issues/281)
* Detect default implementation in newly added interface. [#321](https://github.com/siom79/japicmp/issues/321)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.15.7).

0.15.6 (2022-01-30)
-------------------
* Correct resolution of artifact to compare for ejb packaging. [#302](https://github.com/siom79/japicmp/issues/302)
* Add option to include SNAPSHOTs in compared version. [#301](https://github.com/siom79/japicmp/issues/301)
* Build runs concurrently. [#300](https://github.com/siom79/japicmp/issues/300)
* Fix typo in sample configuration. [#287](https://github.com/siom79/japicmp/issues/287)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.15.6).

0.15.5 (2022-01-29)
-------------------
* METHOD_NEW_DEFAULT is not reported in case default methods overrides other default method. [#312](https://github.com/siom79/japicmp/issues/312)
* Valid processing in case interface becomes class and vice versa. [#309](https://github.com/siom79/japicmp/issues/309)
* Refine CONSTRUCTOR_LESS_ACCESSIBLE evaluation. [#310](https://github.com/siom79/japicmp/issues/310)
* Packing type bundle is supported correctly. [#280](https://github.com/siom79/japicmp/issues/280)
* Upgrade to ant 1.10.11 due to security issues
* Upgrade to jsoup 1.14.2 due to security issues

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.15.5).

0.15.4 (2021-10-06)
-------------------
* ignoreNonResolvableArtifacts is honored for first version of artifact. [#288](https://github.com/siom79/japicmp/issues/299)
* Do not report METHOD_ABSTRACT_ADDED_IN_IMPLEMENTED_INTERFACE if it is implemented in superclass. [#281](https://github.com/siom79/japicmp/issues/281)
* EOptional.or() returns secondChoice instead of this. [#297](https://github.com/siom79/japicmp/issues/297)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.15.4).

0.15.3 (2021-03-06)
-------------------
* Exceptions during the artifact resolution do no longer break the build if the artifact was found. [#284](https://github.com/siom79/japicmp/issues/284)
* Option ignoreNonResolvableArtifacts is evaluated correctly again. [#283](https://github.com/siom79/japicmp/issues/283)
* Workaround was added to support bundle packaging. [#280](https://github.com/siom79/japicmp/issues/280)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.15.3).

0.15.2 (2021-01-07)
-------------------
* New annotations or new enums are no longer tracked as incompatible (regression) [#279](https://github.com/siom79/japicmp/issues/279)
* Updated guava version to 30.0-jre

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.15.2).

0.15.1 (2020-12-30)
-------------------
* No ArtifactNotFoundException when comparison list is build from maven project [#278](https://github.com/siom79/japicmp/issues/278)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.15.1).

0.15.0 (2020-12-30)
-------------------
* The maven plugin runs with Java-16. This also made changes necessary to migrate to the maven-resolver-API. Hence; the japicmp-maven plugin only runs with maven >= 3.1.0 [#275](https://github.com/siom79/japicmp/issues/275)
* New change that is detected: METHOD_DEFAULT_ADDED_IN_IMPLEMENTED_INTERFACE. [#267](https://github.com/siom79/japicmp/issues/267)
* StdoutOutputGenerator does not print superclass if class itself has changed.

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.15.0).

0.14.4 (2020-10-17)
-------------------
* New compatibility change METHOD_NO_LONGER_THROWS_CHECKED_EXCEPTION. [#263](https://github.com/siom79/japicmp/issues/263)
* More detailed output message when skipping the build. [#273](https://github.com/siom79/japicmp/issues/273)
* StdoutOutputGenerator prints modified superclasses if outputOnlyModifications=false. [#272](https://github.com/siom79/japicmp/issues/272)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.14.4).

0.14.3 (2019-12-24)
-------------------
* METHOD_REMOVED_IN_SUPERCLASS is no longer reported if method is moved from superclass to superclass of superclass. [#253](https://github.com/siom79/japicmp/issues/253)
* Added METHOD_ADDED_TO_PUBLIC_CLASS as a new compatibility check. [#241](https://github.com/siom79/japicmp/issues/241)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.14.3).

0.14.2 (2019-11-23)
-------------------
* New properties: japicmp.skip, japicmp.skipXmlReport, japicmp.skipHtmlReport, japicmp.breakBuildOnModifications, japicmp.breakBuildOnBinaryIncompatibleModifications, japicmp.breakBuildOnSourceIncompatibleModifications, japicmp.breakBuildBasedOnSemanticVersioning, japicmp.breakBuildBasedOnSemanticVersioningForMajorVersionZero. [#240](https://github.com/siom79/japicmp/issues/240)
* Do not filer modified classes when outputOnlyModifications is set and all members are unchanged. [#247](https://github.com/siom79/japicmp/issues/247)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.14.2).

0.14.1 (2019-05-01)
-------------------
* New option reportLinkName that allows to define a name for the report link in site reports when using report sets. [#236](https://github.com/siom79/japicmp/issues/236)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.14.1).

0.14.0 (2019-04-14)
-------------------
* Invocations from different reportSets supported. [#232](https://github.com/siom79/japicmp/issues/232)
* Optional dependencies are included, but can be excluded using the new option ignoreMissingOptionalDependency. [#230](https://github.com/siom79/japicmp/issues/230)
* Update to javassist 3.24.0-GA (no longer support for Java 1.7).
* Fixed ErrorOnSemanticIncompatibilityForMajorVersionZero. [#227](https://github.com/siom79/japicmp/issues/227)
* Support 'effective final'. [#229](https://github.com/siom79/japicmp/issues/229)
* Changed link to javassist site. [#233](https://github.com/siom79/japicmp/issues/233)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.14.0).

0.13.1 (2019-02-25)
-------------------
* Do not report METHOD_REMOVED_IN_SUPERCLASS if method is pulled up. [#222](https://github.com/siom79/japicmp/issues/222)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.13.1).

0.13.0 (2018-08-20)
-------------------
* Use javassist 3.23.1-GA.
* Added configuration option <semanticVersionLevel/> to <overrideCompatibilityChangeParameter/>. [#213](https://github.com/siom79/japicmp/issues/213)
* CLI support to error on incompatibilities. [#216](https://github.com/siom79/japicmp/issues/216)
* japicmp-maven-plugin writes now errors to the console if an incompatible change is detected. [#215](https://github.com/siom79/japicmp/issues/215)
* Use MavenParameters to obtain mavenProject in isPomModuleNeedingSkip(). [#210](https://github.com/siom79/japicmp/issues/210)
* CompatibilityChanges only detects ANNOTATION_DEPRECATED_ADDED if the annoation has change status NEW or MODIFIED. [#213](https://github.com/siom79/japicmp/issues/213)
* The two compatibility changes METHOD_NEW_DEFAULT and METHOD_ADDED_TO_INTERFACE are not set simultaneously. [#201](https://github.com/siom79/japicmp/issues/201)
* Added maven dependency on javax.activation. [#177](https://github.com/siom79/japicmp/issues/177)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.13.0).

0.12.0 (2018-05-02)
-------------------
* If a change is evaluated as binary or source incompatible can be configured. [#209](https://github.com/siom79/japicmp/issues/209)
* Proper error message in case class could not loaded from old and new classpath if specified separately. [#200](https://github.com/siom79/japicmp/issues/200)
* Skip pom modules in site report. [#207](https://github.com/siom79/japicmp/issues/207)
* The parameters for exclusive filters are checked in CLI tool. [#202](https://github.com/siom79/japicmp/issues/202)

Available at [Maven Central](https://search.maven.org/search?q=g:com.github.siom79.japicmp%20v:0.12.0).

0.11.1 (2018-03-12)
-------------------
* Reduced extraneous whitespace in the generated HTML report. [#197](https://github.com/siom79/japicmp/issues/197)
* Addition of a default method to an interface or making a previously abstract method to a default method is marked as incompatible. [#201](https://github.com/siom79/japicmp/issues/201)
* japicmp can be build under Oracle JDK 9.0.1 [#182(https://github.com/siom79/japicmp/issues/182)
* If maven artifact is a directory, no stacktrace is printed to stdout. [#196](https://github.com/siom79/japicmp/issues/196)
* If interface/class has been removed/added, the class file format version is printed as 'n.a.'. [#194](https://github.com/siom79/japicmp/issues/194)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.11.1%22).

0.11.0 (2017-10-18)
-------------------
* japicmp has now an Ant task. [#171](https://github.com/siom79/japicmp/issues/171)
* Two new options includeExclusively and excludeExclusively allow to exclude or include sub-packages. [#170](https://github.com/siom79/japicmp/issues/170)
* Changed class file format version is reported. [#168](https://github.com/siom79/japicmp/issues/168)
* Square brackets are escaped in regular expressions for behavior matching. [#176](https://github.com/siom79/japicmp/issues/176)
* japicmp can be build and run under JDK 1.9. [#182](https://github.com/siom79/japicmp/issues/182)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.11.0%22).

0.10.0 (2017-04-02)
-------------------
* The maven plugin relaxes the semantic versioning check for 0.x.x versions, it can be enabled with the option breakBuildBasedOnSemanticVersioningForMajorVersionZero. [#165](https://github.com/siom79/japicmp/issues/165)
* The XML report contains now the old and new version of the two archives compared. [#164](https://github.com/siom79/japicmp/issues/164)
* The maven plugin execution can be skipped using a CLI property (-Djapicmp.skip=true).
* Removed unnecessary XML element titleOptional from report. [#161](https://github.com/siom79/japicmp/issues/161)
* SemverOut now returns 0.0.0 in case no JApiClass(es) are there. [#162](https://github.com/siom79/japicmp/issues/162)
* Method throwing in new version RuntimeException is no longer reported to be source incompatible. [#167](https://github.com/siom79/japicmp/issues/167)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.10.0%22).


0.9.4 (2017-02-16)
-------------------
* exclude option now also works for inner classes and methods/fields of inner classes. [#157](https://github.com/siom79/japicmp/issues/157)
* Added threadSafe=true to @Mojo annotation to suppress @threadSafe warning in parallel builds. [#158](https://github.com/siom79/japicmp/issues/158)
* The automatic detection of old version does no longer only compares the qualifier with SNAPSHOT but checks if it ends with SNAPSHOT. [#160](https://github.com/siom79/japicmp/issues/160)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.9.4%22).

0.9.3 (2016-11-27)
-------------------
* Added new parameters includeModules and excludeModules to maven plugin. [#154](https://github.com/siom79/japicmp/issues/154)
* Do not break build if breakBuildBasedOnSemanticVersioning=true and ignoreMissingOldVersion=true and old version missing. [#153](https://github.com/siom79/japicmp/issues/153)
* FIELD_STATIC_AND_OVERRIDES_STATIC and FIELD_LESS_ACCESSIBLE_THAN_IN_SUPERCLASS should not be reported in case field in superclass is also new. [#154](https://github.com/siom79/japicmp/issues/154)
* Cover more edit operations on class and interface inheritance hierarchies. [#155](https://github.com/siom79/japicmp/issues/155)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.9.3%22).

0.9.2 (2016-11-07)
-------------------
* Illegal characters are removed from filename of diff report. [#152](https://github.com/siom79/japicmp/issues/152)
* If method is new, new checked exception is not considered as source incompatible. [#151](https://github.com/siom79/japicmp/issues/151)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.9.2%22).

0.9.1 (2016-09-28)
-------------------
* Added new option reportOnlyFilename. [#144](https://github.com/siom79/japicmp/issues/144)
* Added new parameter ignoreMissingNewVersion. [#148](https://github.com/siom79/japicmp/issues/148)
* Reworked CompatibilityChanges.forAllSuperclasses() such that evaluate() cannot be called recursively. [#146](https://github.com/siom79/japicmp/pull/146)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.9.1%22).

0.9.0 (2016-08-17)
-------------------
* Added new option --ignore-missing-classes-by-regex for CLI-Tool. [#124](https://github.com/siom79/japicmp/issues/124)
* Added new maven plugin option: breakBuildIfCausedByExclusion. [#126](https://github.com/siom79/japicmp/issues/126)
* Implemented skipDiffReport. [#139](https://github.com/siom79/japicmp/issues/139)
* Changed the maven site japicmp report to be more descriptive. [#141](https://github.com/siom79/japicmp/issues/141)
* Extended automatic detection for new version in case packaging is not jar. [#137](https://github.com/siom79/japicmp/issues/137)
* Moving abstract method to interface is binary compatible. [#140](https://github.com/siom79/japicmp/issues/140)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.9.0%22).

0.8.1 (2016-07-09)
-------------------
* Variable mavenProject in maven-plugin is read from MavenParameters and not from injected field. [#128](https://github.com/siom79/japicmp/issues/128)
* Moving protected field to superclass is no longer marked as binary incompatible. [#132](https://github.com/siom79/japicmp/issues/132)
* Maven plugin can be run without <parameter/> section. [#134](https://github.com/siom79/japicmp/issues/134)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.8.1%22).

0.8.0 (2016-05-14)
-------------------
* Declaration of <newVersion/> and <oldVersion/> should be optional. [#129](https://github.com/siom79/japicmp/issues/129)
* New parameter <oldVersionPattern/> allows filtering of automatically chosen old version. [#129](https://github.com/siom79/japicmp/issues/129)
* Better error message in case exception class could not be loaded from classpath. [#130](https://github.com/siom79/japicmp/issues/130)
* serialVersionUID is ignored for enums. [#131](https://github.com/siom79/japicmp/issues/131)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.8.0%22).

0.7.2 (2016-03-20)
-------------------
* maven plugin has new option to skip XML, HTML and diff report. [#121](https://github.com/siom79/japicmp/issues/121)
* maven-plugin has new option to ignore missing old version. [#122](https://github.com/siom79/japicmp/issues/122)
* Interface moved to abstract class is no longer reported to be source incompatible. [#123](https://github.com/siom79/japicmp/issues/123)
* When file for optional dependency could not be resolved the plugin does not break the build with 'could not resolve dependency...'. [#125](https://github.com/siom79/japicmp/issues/125)
* Improved output if build is broken due to found incompatibilities.

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.8.0%22).

0.7.1 (2016-03-14)
-------------------
* Exceptions declared in method signatures are now tracked and evaluated regarding source incompatibility. [#110](https://github.com/siom79/japicmp/issues/110)
* HTML report now names all incompatible changes additional to the markers * and !. [#115](https://github.com/siom79/japicmp/issues/115)
* Maven plugin has new parameter postAnalysisScript that allows execution of Groovy script after comparison phase. [#120](https://github.com/siom79/japicmp/issues/120)
* Method added to new interface is no longer detected as source incompatible. [#112](https://github.com/siom79/japicmp/issues/112)
* Method that overrides in subinterface method from superinterface is no longer detected as source incompatible. [#113](https://github.com/siom79/japicmp/issues/113)
* Excluded xerces vom maven-reporting dependency in order to prevent warnings from SAXParserImpl. [#109](https://github.com/siom79/japicmp/issues/109)
* Indirectly implemented interfaces are no longer reported as removed. [#119](https://github.com/siom79/japicmp/issues/119)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.7.1%22).

0.7.0 (2016-02-21)
-------------------
* japicmp now also supports tracking of source incompatible changes. [#59](https://github.com/siom79/japicmp/issues/59)
* The XML report now also outputs the reason for each change for better traceability. [#105](https://github.com/siom79/japicmp/issues/105)
* The maven plugin comes now with the new option `breakBuildBasedOnSemanticVersioning` that breaks the build based on the version numbers of the old and new archive(s) assuming they are using semantic versioning. [#108](https://github.com/siom79/japicmp/issues/108)
* The maven plugin now has a new option `packagingSupported` that lets you define for which packaging types the plugin should be invoked. This is useful when the plugin is defined in the root pom and should be executed for all submodules, but you want to exclude some of these submodules by packaging type. [#100](https://github.com/siom79/japicmp/pull/100)
* Fixed NPE in JavadocLikePackageFilter when matching against classes in the default (empty) package. [#106](https://github.com/siom79/japicmp/pull/106)

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.7.0%22).

0.6.2 (2015-12-20)
-------------------
* Change tracking can now be filtered by annotations ([#88](https://github.com/siom79/japicmp/issues/88)).
* Improved error message in case dependent class is not found ([#95](https://github.com/siom79/japicmp/issues/95)).
* Added new option `<ignoreNonResolvableArtifacts/>` for the maven plugin ([#94](https://github.com/siom79/japicmp/issues/94)).
* Added option `--no-annotations` to CLI tool and maven plugin ([#91](https://github.com/siom79/japicmp/issues/91)).
* fixed: Values for XML attribute value of JApiAnnotationElementValue are escaped properly ([#90](https://github.com/siom79/japicmp/issues/90)).

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.6.2%22).

0.6.1 (2015-11-09)
-------------------
* semantic versioning information is now also part of the HTML report ([#81](https://github.com/siom79/japicmp/issues/81))
* title of HTML report is now configurable via maven-plugin ([#84](https://github.com/siom79/japicmp/issues/84))
* line numbers are reported for methods and constructors ([#77](https://github.com/siom79/japicmp/issues/77))
* support for `type` attribute in `japicmp.maven.Dependency`
* resolution filter that does not include optional dependencies([#76](https://github.com/siom79/japicmp/issues/76))
* fixed: methods pulled up to new superinterface are no longer reported as binary incompatible ([#85](https://github.com/siom79/japicmp/issues/85))
* fixed: project dependencies are not resolved transitively ([#83](https://github.com/siom79/japicmp/issues/83))

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.6.1%22).

0.6.0 (2015-10-11)
-------------------
* You can provide now a list of jar files to the CLI tool or a list of dependencies to the maven plugin in order to assemble a report over a bunch of jar files ([#67](https://github.com/siom79/japicmp/issues/67)).
* It is now possible to provide separate classpaths for the old and new version ([#61](https://github.com/siom79/japicmp/issues/61)).
* You can now provide a classifier for the old and new version ([#73](https://github.com/siom79/japicmp/issues/73)).
* The maven plugin provides now an option to specify a separate CSS file for the HTML report ([#63](https://github.com/siom79/japicmp/issues/63)).
* Dependencies declared with one of the dependency elements (`<dependencies/>`, `<oldDependencies/>`, `<newDependencies/>`) are now resolved transitively and all transitive dependencies are added to the classpath ([#75](https://github.com/siom79/japicmp/issues/75)).

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.6.0%22).

0.5.3 (2015-08-16)
-------------------
* Supported maven version is now 3.0.3 instead of 3.1.0 ([#70](https://github.com/siom79/japicmp/issues/70)).
* maven plugin does not fail if run consecutively ([#68](https://github.com/siom79/japicmp/issues/68)).

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.5.3%22).

0.5.2 (2015-08-08)
-------------------
* The maven plugin now also includes transitive dependencies ([#65](https://github.com/siom79/japicmp/issues/65)).
* The maven plugin now automatically skips pom modules and can be configured to not skip them if necessary ([#66](https://github.com/siom79/japicmp/issues/66)).

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.5.2%22).

0.5.1 (2015-07-19)
-------------------
* The new option `--ignore-missing-classes` allows to ignore superclasses or implemented interfaces from third party libraries that are not available on the classpath. [#52](https://github.com/siom79/japicmp/issues/52)
* The maven plugin can be invoked by the `maven-site-plugin` and therewith integrated into the site report. [#33](https://github.com/siom79/japicmp/issues/33)
* The new option `--html-stylesheet` allows to provide an individual CSS stylesheet for the HTML report. [#33](https://github.com/siom79/japicmp/issues/33)
* The maven plugin has a new parameter `skip` that allows to skip its execution (e.g. based on some profile properties). [#56](https://github.com/siom79/japicmp/issues/56)
* Fixed: Exception when class has no superclass (comparing rt.jar).
* Fixed: Parameter `includes` is ignored by the maven plugin.

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.5.1%22).

0.5.0 (2015-05-26)
-------------------
* The parameters `--exclude` and `--include` have been extended such that next to packages now also classes, methods and fields can be excluded or only included. The syntax is similar to the one used for javadoc references: `package.to.include;package.ClassToInclude;package.Class#methodToInclude();package.Class#fieldToInclude`. Please note that the separator char has changed from `,` to `;`. This was necessary as the `,` is now used to separate the arguments for a method in `package.Class#methodWithParams(long,int)` ([#51](https://github.com/siom79/japicmp/issues/51)).
* Parameters classes for methods with the same name but different signatures are no longer resolved through the classpath ([#55](https://github.com/siom79/japicmp/issues/55)).

Available at [Maven Central](http://search.maven.org/#search%7Cga%7C1%7Cg%3A%22com.github.siom79.japicmp%22%20AND%20v%3A%220.5.0%22).
