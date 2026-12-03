package japicmp.output.html;

import japicmp.cmp.ClassesHelper;
import japicmp.cmp.JApiCmpArchive;
import japicmp.cmp.JarArchiveComparatorOptions;
import japicmp.config.Options;
import japicmp.model.JApiClass;
import japicmp.util.*;
import javassist.*;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.Is.is;
import static org.hamcrest.core.StringContains.containsString;

class HtmlOutputGeneratorTest {

	@Test
	void testHtmlReport() throws Exception {
		JarArchiveComparatorOptions options = new JarArchiveComparatorOptions();
		options.setIncludeSynthetic(true);
		List<JApiClass> jApiClasses = ClassesHelper.compareClasses(options, new ClassesHelper.ClassesGenerator() {
			@Override
			public List<CtClass> createOldClasses(ClassPool classPool) throws CannotCompileException {
				CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
				CtMethodBuilder.create().publicAccess().name("toBeRemoved").returnType(CtClass.booleanType).addToClass(ctClass);
				return Collections.singletonList(ctClass);
			}

			@Override
			public List<CtClass> createNewClasses(ClassPool classPool) throws CannotCompileException, NotFoundException {
				CtClass newInterface = CtInterfaceBuilder.create().name("NewInterface").addToClassPool(classPool);
				CtClass superclass = CtClassBuilder.create().name("japicmp.Superclass").addToClassPool(classPool);
				CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").withSuperclass(superclass).implementsInterface(newInterface).addToClassPool(classPool);
				CtMethodBuilder.create().publicAccess().name("newMethod").returnType(CtClass.booleanType).addToClass(ctClass);
				CtFieldBuilder.create().type(CtClass.booleanType).name("bField").addToClass(ctClass);
				CtConstructorBuilder.create().publicAccess().parameters(new CtClass[] {CtClass.intType, CtClass.booleanType}).exceptions(new CtClass[] {classPool.get("java.lang.Exception")}).addToClass(ctClass);
				return Arrays.asList(ctClass, superclass);
			}
		});
		Options reportOptions = Options.newDefault();
		reportOptions.setIgnoreMissingClasses(true);
		HtmlOutputGenerator generator = new HtmlOutputGenerator(jApiClasses, reportOptions, new HtmlOutputGeneratorOptions());

		HtmlOutput htmlOutput = generator.generate();

		Files.write(Paths.get(System.getProperty("user.dir"), "target", "report.html"), htmlOutput.getHtml().getBytes(StandardCharsets.UTF_8));
		Document document = Jsoup.parse(htmlOutput.getHtml());
		assertThat(document.select("#meta-accessmodifier-value").text(), is("PROTECTED"));
		assertThat(document.select("#warning-missingclasses").text(), containsString("WARNING"));
	}

	@Test
	void testSummaryOnly() throws Exception {
		JarArchiveComparatorOptions jarArchiveComparatorOptions = new JarArchiveComparatorOptions();
		List<JApiClass> jApiClasses = ClassesHelper.compareClasses(jarArchiveComparatorOptions, new ClassesHelper.ClassesGenerator() {
			@Override
			public List<CtClass> createOldClasses(ClassPool classPool) throws Exception {
				CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").withAnnotation("japicmp.Annotation").addToClassPool(classPool);
				CtFieldBuilder.create().type(CtClass.intType).name("foo").addToClass(ctClass);
				CtMethodBuilder.create().publicAccess().returnType(CtClass.intType).name("bar").addToClass(ctClass);
				CtConstructorBuilder.create().publicAccess().addToClass(ctClass);
				return Collections.singletonList(ctClass);
			}

			@Override
			public List<CtClass> createNewClasses(ClassPool classPool) {
				CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
				return Collections.singletonList(ctClass);
			}
		});

		Options reportOptions = Options.newDefault();
		reportOptions.setIgnoreMissingClasses(true);
		HtmlOutputGenerator generator = new HtmlOutputGenerator(jApiClasses, reportOptions, new HtmlOutputGeneratorOptions());

		HtmlOutput htmlOutput = generator.generate();

		Document document = Jsoup.parse(htmlOutput.getHtml());
		assertThat(document.select("#meta-accessmodifier-value").text(), is("PROTECTED"));
		assertThat(document.select("#warning-missingclasses").text(), containsString("WARNING"));

		String summary = document.select("#japicmp-toc").text();
		assertThat(summary, containsString("japicmp.Test"));

		String details = document.select(new Evaluator.Id("japicmp.Test")).text();
		assertThat(document.select(new Evaluator.Id("japicmp.Test")).select("summary .badge.kind").text(), containsString("modified class"));
		assertThat(document.select(new Evaluator.Id("japicmp.Test")).select("article.change[data-kind=annotation] .tag").text(), is("ANNOTATION_REMOVED"));
		assertThat(details, containsString("FIELD_REMOVED"));
		assertThat(details, containsString("CONSTRUCTOR_REMOVED"));
		assertThat(details, containsString("METHOD_REMOVED"));
		assertThat(details, containsString("ANNOTATION_REMOVED"));

		reportOptions.setReportOnlySummary(true);
		htmlOutput = generator.generate();

		document = Jsoup.parse(htmlOutput.getHtml());
		assertThat(document.select("#meta-accessmodifier-value").text(), is("PROTECTED"));
		assertThat(document.select("#warning-missingclasses").text(), containsString("WARNING"));

		summary = document.select("#japicmp-toc").text();
		assertThat(summary, containsString("japicmp.Test"));

		details = document.select(new Evaluator.Id("japicmp.Test")).text();
		assertThat(details, not(containsString("FIELD_REMOVED")));
		assertThat(details, not(containsString("CONSTRUCTOR_REMOVED")));
		assertThat(details, not(containsString("METHOD_REMOVED")));
		assertThat(details, not(containsString("ANNOTATION_REMOVED")));
	}

	@Test
	void testHtmlReportContainsCreationTimestampAndAbsolutePathsByDefault() {
		Options reportOptions = createOptionsWithArchives();

		String html = generateHtml(reportOptions);

		assertThat(html, containsString("Created:"));
		assertThat(html, containsString(new File("dir", "old-1.0.jar").getAbsolutePath()));
	}

	@Test
	void testHtmlReportIsReproducible() {
		Options reportOptions = createOptionsWithArchives();
		reportOptions.setReproducibleReport(true);

		String html = generateHtml(reportOptions);

		assertThat(html, not(containsString("Created:")));
		assertThat(html, not(containsString(new File("dir", "old-1.0.jar").getAbsolutePath())));
		assertThat(html, containsString("old-1.0.jar"));
		assertThat(html, containsString("new-2.0.jar"));
		assertThat(generateHtml(reportOptions), is(html));
	}

	@Test
	void testClassLevelBreakingChangeIsShownAsRowAndCounted() throws Exception {
		Document document = report(classPool -> Collections.singletonList(CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool)),
			classPool -> Collections.singletonList(CtClassBuilder.create().name("japicmp.Test").finalModifier().addToClassPool(classPool)), true);

		Elements classRow = document.select(new Evaluator.Id("japicmp.Test")).select("article.change[data-kind=class]");
		assertThat(classRow.size(), is(1));
		assertThat(classRow.attr("data-sev"), is("bin"));
		assertThat(classRow.attr("data-status"), is("MODIFIED"));
		assertThat(classRow.select(".tag").text(), containsString("CLASS_NOW_NOT_EXTENDABLE"));
		assertThat(classRow.select(".ln.minus").first().wholeText(), is("−public class Test"));
		assertThat(classRow.select(".ln.plus ins").text(), is("final"));
		Elements binaryTile = document.select(".summary .tile.bin");
		assertThat(binaryTile.select(".n").text(), is("1"));
		assertThat(binaryTile.attr("href"), is("#" + classRow.attr("id")));
		assertThat(document.select(new Evaluator.Id("japicmp.Test")).select("summary .counts").text(), containsString("1 binary"));
	}

	@Test
	void testChangeOfImplementedInterfaceIsOnlyShownAtTheInterface() throws Exception {
		Document document = report(classPool -> {
			CtClass ctInterface = CtInterfaceBuilder.create().name("japicmp.I").addToClassPool(classPool);
			CtClass ctClass = CtClassBuilder.create().name("japicmp.C").implementsInterface(ctInterface).addToClassPool(classPool);
			CtMethodBuilder.create().publicAccess().returnType(CtClass.voidType).name("m").addToClass(ctClass);
			return Arrays.asList(ctInterface, ctClass);
		}, classPool -> {
			CtClass ctInterface = CtInterfaceBuilder.create().name("japicmp.I").addToClassPool(classPool);
			CtMethodBuilder.create().publicAccess().abstractMethod().returnType(CtClass.voidType).name("m").addToClass(ctInterface);
			CtClass ctClass = CtClassBuilder.create().name("japicmp.C").implementsInterface(ctInterface).addToClassPool(classPool);
			CtMethodBuilder.create().publicAccess().returnType(CtClass.voidType).name("m").addToClass(ctClass);
			return Arrays.asList(ctInterface, ctClass);
		}, false);

		// the new abstract method breaks other implementations of the interface, so it is shown on the card of the interface
		Elements interfaceEntry = document.select(new Evaluator.Id("japicmp.I"));
		assertThat(interfaceEntry.select("article.change[data-kind=method]").attr("data-sev"), is("src"));
		// C already implements the method: its relation to the interface has not changed and is not incompatible
		Elements classEntry = document.select(new Evaluator.Id("japicmp.C"));
		assertThat(classEntry.select("article.change[data-kind=interface]").isEmpty(), is(true));
		assertThat(classEntry.select(".classmeta .chip[data-kind=interface] a").attr("href"), is("#japicmp.I"));
		assertThat(document.select(".summary .tile.src .n").text(), is("1"));
	}

	@Test
	void testAddedInterfaceIsShownAsRow() throws Exception {
		Document document = report(classPool -> Collections.singletonList(CtClassBuilder.create().name("japicmp.C").addToClassPool(classPool)),
			classPool -> {
				CtClass ctInterface = CtInterfaceBuilder.create().name("japicmp.I").addToClassPool(classPool);
				return Collections.singletonList(CtClassBuilder.create().name("japicmp.C").implementsInterface(ctInterface).addToClassPool(classPool));
			}, true);

		Elements interfaceRow = document.select(new Evaluator.Id("japicmp.C")).select("article.change[data-kind=interface]");
		assertThat(interfaceRow.attr("data-status"), is("NEW"));
		assertThat(interfaceRow.attr("data-sev"), is("ok"));
		assertThat(interfaceRow.select(".tag").text(), is("INTERFACE_ADDED"));
		assertThat(document.select(new Evaluator.Id("japicmp.C")).select(".classmeta .chip[data-kind=interface]").isEmpty(), is(true));
		// INTERFACE_ADDED is recorded at the class, but it is shown and counted only once
		assertThat(document.select(new Evaluator.Id("japicmp.C")).select("article.change[data-kind=class]").isEmpty(), is(true));
		assertThat(document.select(".summary .tile.ok .n").text(), is("1"));
	}

	@Test
	void testAnnotationChangeOfClassIsOnlyShownOnce() throws Exception {
		Document document = report(classPool -> Collections.singletonList(CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool)),
			classPool -> Collections.singletonList(CtClassBuilder.create().name("japicmp.Test").withAnnotation("java.lang.Deprecated").addToClassPool(classPool)), true);

		Elements classEntry = document.select(new Evaluator.Id("japicmp.Test"));
		assertThat(classEntry.select("article.change[data-kind=class]").isEmpty(), is(true));
		assertThat(classEntry.select("article.change[data-kind=annotation] .tag").text(), is("ANNOTATION_DEPRECATED_ADDED"));
		assertThat(document.select(".summary .tile.ok .n").text(), is("1"));
	}

	@Test
	void testMemberWithOnlyAnnotationChangeIsCountedAsChange() throws Exception {
		Document document = report(classPool -> {
			CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
			CtMethodBuilder.create().publicAccess().name("m").returnType(CtClass.intType).addToClass(ctClass);
			return Collections.singletonList(ctClass);
		}, classPool -> {
			CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
			CtMethodBuilder.create().publicAccess().name("m").returnType(CtClass.intType).withAnnotation("java.lang.Deprecated").addToClass(ctClass);
			return Collections.singletonList(ctClass);
		}, true);

		// the method itself is UNCHANGED in the model, but got a new annotation
		Elements row = document.select("article.change[data-kind=method]");
		assertThat(row.attr("data-status"), is("MODIFIED"));
		assertThat(row.select(".tag").text(), is("ANNOTATION_DEPRECATED_ADDED"));
		assertThat(row.select(".ln.plus ins").text(), is("@Deprecated"));
		assertThat(document.select(".summary .tile.ok .n").text(), is("1"));
	}

	@Test
	void testUnchangedMembersAreNotCountedAsCompatibleChanges() throws Exception {
		Document document = report(classPool -> {
			CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
			CtMethodBuilder.create().publicAccess().name("unchanged").returnType(CtClass.intType).addToClass(ctClass);
			return Collections.singletonList(ctClass);
		}, classPool -> {
			CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
			CtMethodBuilder.create().publicAccess().name("unchanged").returnType(CtClass.intType).addToClass(ctClass);
			CtMethodBuilder.create().publicAccess().name("added").returnType(CtClass.intType).addToClass(ctClass);
			return Collections.singletonList(ctClass);
		}, false);

		assertThat(document.select("article.change[data-status=UNCHANGED]").size(), is(1));
		assertThat(document.select(".summary .tile.ok .n").text(), is("1"));
		assertThat(document.select(".summary .tile.ok .l").text(), is("Compatible changes"));
		assertThat(document.select(".summary .tile.ok").attr("href"), is("#" + document.select("article.change[data-status=NEW]").attr("id")));
		assertThat(document.select(new Evaluator.Id("japicmp.Test")).select("article.change[data-kind=class]").isEmpty(), is(true));
	}

	@Test
	void testSerializationIncompatibilityIsNotReportedAsBinaryIncompatible() throws Exception {
		Document document = report(classPool -> Collections.singletonList(serializableClass(classPool, 1L)),
			classPool -> Collections.singletonList(serializableClass(classPool, 2L)), true);

		Elements row = document.select("article.change[data-kind=serialization]");
		assertThat(row.size(), is(1));
		assertThat(row.attr("data-sev"), is("ser"));
		assertThat(row.select(".badge.ser").text(), containsString("Serialization incompatible"));
		assertThat(row.select(".ln.minus del").text(), is("static final long serialVersionUID = 1L"));
		assertThat(row.select(".ln.plus ins").text(), is("static final long serialVersionUID = 2L"));
		assertThat(document.select(".summary .tile.bin .n").text(), is("0"));
		assertThat(document.select(".summary .tile.src .n").text(), is("0"));
		assertThat(document.select(".summary .tile.ser .n").text(), is("1"));
		assertThat(document.select(".summary").hasClass("wide"), is(true));
		Elements classEntry = document.select(new Evaluator.Id("japicmp.Test"));
		assertThat(classEntry.select("summary > .badge.ser").isEmpty(), is(false));
		assertThat(classEntry.select("summary .badge.bin").isEmpty(), is(true));
	}

	@Test
	void testSerializationTileIsOnlyShownWhenNeeded() throws Exception {
		Document document = report(classPool -> Collections.singletonList(CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool)),
			classPool -> Collections.singletonList(CtClassBuilder.create().name("japicmp.Test").finalModifier().addToClassPool(classPool)), true);

		assertThat(document.select(".summary .tile.ser").isEmpty(), is(true));
		assertThat(document.select(".summary").hasClass("wide"), is(false));
	}

	@Test
	void testMethodSignatureDiff() throws Exception {
		Document document = report(classPool -> {
			CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
			CtMethodBuilder.create().publicAccess().name("m").returnType(CtClass.intType).parameter(classPool.get("java.lang.String")).addToClass(ctClass);
			return Collections.singletonList(ctClass);
		}, classPool -> {
			CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
			CtMethodBuilder.create().publicAccess().staticAccess().name("m").returnType(CtClass.longType).parameter(classPool.get("java.lang.String"))
				.exceptions(new CtClass[]{classPool.get("java.io.IOException")}).addToClass(ctClass);
			return Collections.singletonList(ctClass);
		}, true);

		Elements row = document.select("article.change[data-kind=method]");
		assertThat(row.size(), is(1));
		assertThat(row.attr("data-sev"), is("bin"));
		assertThat(row.select(".member").text(), is("m(String)"));
		assertThat(row.select(".tag").eachText(), hasItems("METHOD_NOW_STATIC", "METHOD_RETURN_TYPE_CHANGED", "METHOD_NOW_THROWS_CHECKED_EXCEPTION"));
		assertThat(row.select(".ln.minus").first().wholeText(), is("−public int m(String)"));
		assertThat(row.select(".ln.minus del").eachText(), is(Collections.singletonList("int")));
		assertThat(row.select(".ln.plus").first().wholeText(), is("+public static long m(String) throws java.io.IOException"));
		assertThat(row.select(".ln.plus ins").eachText(), is(Arrays.asList("static", "long", "throws java.io.IOException")));
		assertThat(row.select(".ln.plus abbr").attr("title"), is("java.lang.String"));
	}

	@Test
	void testFieldGenericsDiff() throws Exception {
		Document document = report(classPool -> {
			CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
			CtField field = CtFieldBuilder.create().type(classPool.get("java.util.List")).name("list").addToClass(ctClass);
			field.setGenericSignature("Ljava/util/List<Ljava/lang/String;>;");
			return Collections.singletonList(ctClass);
		}, classPool -> {
			CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
			CtField field = CtFieldBuilder.create().type(classPool.get("java.util.List")).name("list").addToClass(ctClass);
			field.setGenericSignature("Ljava/util/List<Ljava/lang/Integer;>;");
			return Collections.singletonList(ctClass);
		}, false);

		Elements row = document.select("article.change[data-kind=field]");
		assertThat(row.size(), is(1));
		assertThat(row.select(".ln.minus del").text(), is("java.util.List<String>"));
		assertThat(row.select(".ln.plus ins").text(), is("java.util.List<Integer>"));
	}

	@Test
	void testOverloadedMethodsGetUniqueAnchors() throws Exception {
		Document document = report(classPool -> Collections.singletonList(CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool)),
			classPool -> {
				CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").addToClassPool(classPool);
				CtMethodBuilder.create().publicAccess().name("m").returnType(CtClass.voidType).parameter(CtClass.intType).addToClass(ctClass);
				CtMethodBuilder.create().publicAccess().name("m").returnType(CtClass.voidType).parameter(CtClass.longType).addToClass(ctClass);
				return Collections.singletonList(ctClass);
			}, true);

		assertThat(document.select("article.change[data-kind=method]").eachAttr("id"), is(Arrays.asList("japicmp-Test-m", "japicmp-Test-m-2")));
	}

	@Test
	void testAnchorsOfClassesWithSameSimpleNameDoNotDependOnEachOther() throws Exception {
		Document document = report(classPool -> Arrays.asList(CtClassBuilder.create().name("a.Test").addToClassPool(classPool),
				CtClassBuilder.create().name("b.Test").addToClassPool(classPool)),
			classPool -> {
				CtClass first = CtClassBuilder.create().name("a.Test").addToClassPool(classPool);
				CtMethodBuilder.create().publicAccess().name("m").returnType(CtClass.voidType).addToClass(first);
				CtClass second = CtClassBuilder.create().name("b.Test").addToClassPool(classPool);
				CtMethodBuilder.create().publicAccess().name("m").returnType(CtClass.voidType).addToClass(second);
				return Arrays.asList(first, second);
			}, true);

		assertThat(document.select(new Evaluator.Id("a.Test")).select("article.change[data-kind=method]").attr("id"), is("a-Test-m"));
		assertThat(document.select(new Evaluator.Id("b.Test")).select("article.change[data-kind=method]").attr("id"), is("b-Test-m"));
	}

	@Test
	void testThemeSwitch() {
		Document document = Jsoup.parse(generateHtml(createOptionsWithArchives()));

		Elements button = document.select("header .headbar button#japicmp-theme");
		assertThat(button.size(), is(1));
		assertThat(button.hasAttr("hidden"), is(true));
		assertThat(button.select(".label").text(), is("Dark theme"));
		assertThat(document.head().select("script").html(), containsString("data-japicmp-theme"));
		String style = document.head().select("style").html();
		assertThat(style, containsString(":root[data-japicmp-theme=\"light\"] .japicmp"));
		assertThat(style, containsString(":root[data-japicmp-theme=\"dark\"] .japicmp"));
	}

	private static CtClass serializableClass(ClassPool classPool, long serialVersionUid) throws Exception {
		CtClass ctClass = CtClassBuilder.create().name("japicmp.Test").implementsInterface(classPool.get("java.io.Serializable")).addToClassPool(classPool);
		CtFieldBuilder.create().type(CtClass.longType).name("serialVersionUID").privateAccess().staticAccess().finalAccess()
			.withConstantValue(serialVersionUid).addToClass(ctClass);
		return ctClass;
	}

	private interface ClassesFactory {
		List<CtClass> create(ClassPool classPool) throws Exception;
	}

	private static Document report(ClassesFactory oldClasses, ClassesFactory newClasses, boolean onlyModifications) throws Exception {
		List<JApiClass> jApiClasses = ClassesHelper.compareClasses(new JarArchiveComparatorOptions(), new ClassesHelper.ClassesGenerator() {
			@Override
			public List<CtClass> createOldClasses(ClassPool classPool) throws Exception {
				return oldClasses.create(classPool);
			}

			@Override
			public List<CtClass> createNewClasses(ClassPool classPool) throws Exception {
				return newClasses.create(classPool);
			}
		});
		Options reportOptions = Options.newDefault();
		reportOptions.setIgnoreMissingClasses(true);
		reportOptions.setOutputOnlyModifications(onlyModifications);
		return Jsoup.parse(new HtmlOutputGenerator(jApiClasses, reportOptions, new HtmlOutputGeneratorOptions()).generate().getHtml());
	}

	private static Options createOptionsWithArchives() {
		Options reportOptions = Options.newDefault();
		reportOptions.setOldArchives(Collections.singletonList(new JApiCmpArchive(new File("dir", "old-1.0.jar"), "1.0")));
		reportOptions.setNewArchives(Collections.singletonList(new JApiCmpArchive(new File("dir", "new-2.0.jar"), "2.0")));
		return reportOptions;
	}

	private static String generateHtml(Options reportOptions) {
		HtmlOutputGenerator generator = new HtmlOutputGenerator(Collections.emptyList(), reportOptions, new HtmlOutputGeneratorOptions());
		return generator.generate().getHtml();
	}
}
