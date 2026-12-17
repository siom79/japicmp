# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

japicmp compares two versions of a jar archive and reports binary/source compatibility changes. It is usable as a CLI, a library, a Maven plugin and an Ant task.

## Build & test

```bash
mvn -B install                                   # full build incl. all tests (same as CI)
mvn -pl japicmp test                             # core module unit tests only
mvn -pl japicmp test -Dtest=HtmlOutputGeneratorTest            # single test class
mvn -pl japicmp test -Dtest=HtmlOutputGeneratorTest#testName   # single test method
mvn site                                         # spotbugs, checkstyle and japicmp reports
./run-in-maven-docker.sh 3.8.4-openjdk-17-slim   # clean install inside a given maven docker image
```

- Tests in `japicmp-testbase/*` depend on installed artifacts of `japicmp`, `japicmp-maven-plugin` and `japicmp-ant-task`, so after changing those run `mvn install -DskipTests` first. Then run them with e.g. `mvn -pl japicmp-testbase/japicmp-test test -Dtest=BasicTest`.
- Source/target is **Java 8**, and CI builds on Java 8, 11, 17, 21 and 25. Don't use language features or APIs newer than Java 8.
- In its `verify` phase the `japicmp` module checks its own jar against the last release, using a pinned old `japicmp-maven-plugin` version (0.23.0, pinned to avoid a cyclic dependency).
- Formatting follows `.editorconfig`: **tabs** (width 4), LF line endings, final newline.

## Coding rules

- Write clean code: small methods with one responsibility, expressive names for classes, methods, fields and variables, no duplicated logic, no dead or commented-out code.
- Comments only explain what the code itself cannot show: the *why* behind a decision, a non-obvious constraint (e.g. a JLS or class file format rule, a javassist quirk, Java 8 compatibility), or a workaround. Don't write comments that restate what the code does; improve the naming or extract a method instead.

## Modules

- `japicmp/`: the core library and CLI (`japicmp.JApiCmp` main → `cli.JApiCli`). Packaging also builds the `jar-with-dependencies`.
- `japicmp-maven-plugin/`: `JApiCmpMojo` (goal `cmp`) and `JApiCmpReport` (site report). `JApiCmpProcessor` resolves the old and new artifacts and drives the comparison. It supports post-analysis Groovy scripts and break-build rules (`BreakBuild`).
- `japicmp-ant-task/`: Ant integration.
- `japicmp-testbase/`: integration tests. `japicmp-test-v1` and `japicmp-test-v2` (and `japicmp-test2-v*`) are two versions of a fixture library. `japicmp-test` compares their jars (copied by `maven-dependency-plugin`, see `test/util/Helper`). The `japicmp-test-maven-plugin-*` and `japicmp-test-ant-task` modules exercise the plugin and the Ant task in real builds.
- `src/site/markdown/`: website docs (CLI, Maven plugin, Ant task, Examples, ReleaseNotes). Update these when you change options or output.

## Architecture of the core (`japicmp/src/main/java/japicmp`)

1. **Options**: `config.Options` holds the user options (CLI parsing in `cli.CliParser`, and the Maven plugin maps its parameters onto it). `cmp.JarArchiveComparatorOptions.of(options)` derives the comparator options.
2. **Loading**: `cmp.JarArchiveComparator` loads the classes with **javassist** (`ClassPool`/`CtClass`), not reflection, so dependencies of the compared jars are optional. A missing class on the classpath is handled according to the classpath mode and options.
3. **Diffing**: `cmp.ClassesComparator` pairs the old and new `CtClass`es and builds a tree of `model.JApi*` objects (`JApiClass` → `JApiMethod`, `JApiConstructor`, `JApiField`, `JApiAnnotation`, modifiers, superclass, interfaces, generics…). Each node has a `JApiChangeStatus` (NEW/REMOVED/UNCHANGED/MODIFIED).
4. **Compatibility**: `compat.CompatibilityChanges` walks the tree afterwards and attaches `JApiCompatibilityChange`s. The change types and their binary/source/semver classification are defined in `model.JApiCompatibilityChangeType`. Adding a new kind of incompatibility usually means adding an enum constant there plus detection logic in `CompatibilityChanges`.
5. **Filtering**: `filter/` (package, class, method, field and annotation include/exclude, javadoc-like patterns) is applied while loading. `output.OutputFilter` additionally filters the result tree for reporting (only modifications, only incompatible, synthetic).
6. **Output**: generators in `output/` (`stdout`, `xml` via JAXB, `markdown`, `html`, `semver`, `incompatible`). `versioning/` computes the semantic version verdict.

### HTML report

- `output/html/HtmlOutputGenerator` produces a single page report. Its templates are `src/main/resources/html/report.html`, `report.css` and `report.js`. They are loaded by `TemplateEngine` and inlined into the page, so the output is one self-contained HTML file.
- `HtmlOutputGeneratorOld` keeps the pre-0.28 report available (CLI `--html-file-old`, Maven parameter `htmlOutputOld`). Don't change its output when you work on the new report.

## Release

Releases run through the GitHub `release.yml` action on a `release-v0.XX.X` branch after `src/site/markdown/ReleaseNotes.md` is updated (details in README.md). Don't bump versions manually.
