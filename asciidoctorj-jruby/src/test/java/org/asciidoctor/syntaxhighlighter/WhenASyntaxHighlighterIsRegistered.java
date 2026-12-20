package org.asciidoctor.syntaxhighlighter;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import java.util.stream.Stream;

import org.asciidoctor.Asciidoctor;
import org.asciidoctor.Attributes;
import org.asciidoctor.Options;
import org.asciidoctor.SafeMode;
import org.asciidoctor.ast.Document;
import org.asciidoctor.extension.LocationType;
import org.asciidoctor.jruby.internal.JRubyRuntimeContext;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class WhenASyntaxHighlighterIsRegistered {

    public static final String NAME_SYNTAXHIGHLIGHTER = "test";

    private Asciidoctor asciidoctor = Asciidoctor.Factory.create();

    public static class TestHighlighter implements SyntaxHighlighterAdapter {

        public TestHighlighter(String name, String backend, Map<String, Object> options) {
            if (!NAME_SYNTAXHIGHLIGHTER.equals(name)) {
                throw new IllegalArgumentException("Expected highlighter name " + NAME_SYNTAXHIGHLIGHTER + ", got " + name);
            }
            if (!"html5".equals(backend)) {
                throw new IllegalArgumentException("Expected backend html5, got " + backend);
            }
            Document document = (Document) options.get("document");
            if (!"Test Document".equals(document.getDoctitle())) {
                throw new IllegalArgumentException("Expected doctitle 'Test Document', got '" + document.getDoctitle() + "'");
            }
        }

        @Override
        public boolean hasDocInfo(LocationType location) {
            return true;
        }

        @Override
        public String getDocinfo(LocationType location, Document document, Map<String, Object> options) {
            switch (location) {
                case HEADER:
                    return "<meta name=\"testhighlighter\" content=\"HeaderDocInfo\">";
                case FOOTER:
                    return "<div class=\"testhighlighter\">FooterDocInfo</div>";
                default:
                    throw new IllegalArgumentException("Unexpected location: " + location);
            }
        }
    }

    public static class HeaderOnlyHighlighter extends TestHighlighter {
        public HeaderOnlyHighlighter(String name, String backend, Map<String, Object> options) {
            super(name, backend, options);
        }

        @Override
        public boolean hasDocInfo(LocationType location) {
            return location == LocationType.HEADER;
        }
    }

    public static class FooterOnlyHighlighter extends TestHighlighter {
        public FooterOnlyHighlighter(String name, String backend, Map<String, Object> options) {
            super(name, backend, options);
        }

        @Override
        public boolean hasDocInfo(LocationType location) {
            return location == LocationType.FOOTER;
        }
    }

    public static class HeaderAndFooterHighlighter extends TestHighlighter {
        public HeaderAndFooterHighlighter(String name, String backend, Map<String, Object> options) {
            super(name, backend, options);
        }

        @Override
        public boolean hasDocInfo(LocationType location) {
            return true;
        }
    }

    public static class NoneHighlighter extends TestHighlighter {
        public NoneHighlighter(String name, String backend, Map<String, Object> options) {
            super(name, backend, options);
        }

        @Override
        public boolean hasDocInfo(LocationType location) {
            return false;
        }
    }

    private static final String DOC = """
            = Test Document

            [source,java]
            ----
            System.out.println("Hello World");
            ----""";

    public static class DefaultOptionsHighlighter extends HighlightJsHighlighter {
        public DefaultOptionsHighlighter(String name, String backend, Map<String, Object> options) {
            assertThat(backend).isEqualTo("html5");
            assertThat(options).isEmpty();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"'test'", "'test', 'html5'", "'test', 'html5', nil"})
    void shouldAcceptMissingOrNilOptions(String arguments) {
        asciidoctor.getSyntaxHighlighterRegistry().register(DefaultOptionsHighlighter.class, NAME_SYNTAXHIGHLIGHTER);

        String name = JRubyRuntimeContext.get(asciidoctor).evalScriptlet(
                "Asciidoctor::SyntaxHighlighter.for('test').new(" + arguments + ").name").asJavaString();
        assertThat(name).isEqualTo(NAME_SYNTAXHIGHLIGHTER);
    }

    @Test
    void shouldKeepOptionsWhenBackendIsNil() {
        // TestHighlighter checks the default backend and the document passed in the options.
        asciidoctor.getSyntaxHighlighterRegistry().register(TestHighlighter.class, NAME_SYNTAXHIGHLIGHTER);

        String name = JRubyRuntimeContext.get(asciidoctor).evalScriptlet(
                "Asciidoctor::SyntaxHighlighter.for('test').new('test', nil, { document: Asciidoctor.load('= Test Document') }).name")
                .asJavaString();
        assertThat(name).isEqualTo(NAME_SYNTAXHIGHLIGHTER);
    }

    static Stream<Arguments> highlighters() {
        return Stream.of(
                Arguments.of(HeaderOnlyHighlighter.class, true, false),
                Arguments.of(FooterOnlyHighlighter.class, false, true),
                Arguments.of(HeaderAndFooterHighlighter.class, true, true),
                Arguments.of(NoneHighlighter.class, false, false));
    }

    @ParameterizedTest(name = "{0} should create header docinfo {1} and footer docinfo {2}")
    @MethodSource("highlighters")
    void shouldCreateHeaderAndFooterDocinfo(Class<? extends SyntaxHighlighterAdapter> highlighter,
            boolean expectHeader, boolean expectFooter) {

        // expect:
        asciidoctor.getSyntaxHighlighterRegistry().register(highlighter, NAME_SYNTAXHIGHLIGHTER);
        String html = asciidoctor.convert(DOC, Options.builder()
                .safe(SafeMode.UNSAFE)
                .standalone(true)
                .attributes(
                        Attributes.builder().sourceHighlighter(NAME_SYNTAXHIGHLIGHTER).build())
                .build());

        org.jsoup.nodes.Document doc = Jsoup.parse(html);

        boolean hasHeaderDocInfo = doc.head().getElementsByTag("meta").stream()
                .anyMatch(it -> it.attr("name").equals("testhighlighter"));

        assertThat(hasHeaderDocInfo).isEqualTo(expectHeader);

        boolean hasFooterDocInfo = !doc.body().select("div.testhighlighter").isEmpty();

        assertThat(hasFooterDocInfo).isEqualTo(expectFooter);
    }

}
