package org.asciidoctor.java.api.syntaxhighlighter;

import org.asciidoctor.java.api.AsciidoctorJavaImpl;
import org.asciidoctor.syntaxhighlighter.SyntaxHighlighterAdapter;
import org.asciidoctor.syntaxhighlighter.SyntaxHighlighterRegistry;

/**
 * The {@link SyntaxHighlighterRegistry} of the AsciidoctorJ API: the syntax highlighters are registered with the
 * Asciidoctor instance.
 */
public class SyntaxHighlighterRegistryImpl implements SyntaxHighlighterRegistry {
    private final AsciidoctorJavaImpl asciidoctor;

    public SyntaxHighlighterRegistryImpl(AsciidoctorJavaImpl asciidoctor) {
        this.asciidoctor = asciidoctor;
    }

    @Override
    public void register(Class<? extends SyntaxHighlighterAdapter> sourceHighlighter, String... names) {
        for (String name : names) {
            asciidoctor.getSyntaxHighlighters().put(name, sourceHighlighter);
        }
    }
}
