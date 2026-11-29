package org.asciidoctor.jruby.extension;

import java.io.InputStream;

/**
 * A registry for Ruby extensions, which only makes sense with an implementation that embeds Asciidoctor (Ruby)
 * using JRuby.
 * <p>
 * This interface replaces {@link org.asciidoctor.extension.RubyExtensionRegistry}, which is removed from the API
 * in AsciidoctorJ 4.0.
 *
 * @see org.asciidoctor.jruby.AsciidoctorJRuby#rubyExtensionRegistry()
 */
@SuppressWarnings("deprecation")
public interface RubyExtensionRegistry extends org.asciidoctor.extension.RubyExtensionRegistry {

    @Override
    RubyExtensionRegistry requireLibrary(String requiredLibrary);

    @Override
    RubyExtensionRegistry loadClass(InputStream rubyClassStream);

    @Override
    RubyExtensionRegistry preprocessor(String preprocessor);

    @Override
    RubyExtensionRegistry postprocessor(String postprocessor);

    @Override
    RubyExtensionRegistry docinfoProcessor(String docinfoProcessor);

    @Override
    RubyExtensionRegistry includeProcessor(String includeProcessor);

    @Override
    RubyExtensionRegistry treeprocessor(String treeProcessor);

    @Override
    RubyExtensionRegistry block(String blockName, String blockProcessor);

    @Override
    RubyExtensionRegistry block(String blockProcessor);

    @Override
    RubyExtensionRegistry blockMacro(String blockName, String blockMacroProcessor);

    @Override
    RubyExtensionRegistry blockMacro(String blockMacroProcessor);

    @Override
    RubyExtensionRegistry inlineMacro(String blockName, String inlineMacroProcessor);

    @Override
    RubyExtensionRegistry inlineMacro(String inlineMacroProcessor);

}
