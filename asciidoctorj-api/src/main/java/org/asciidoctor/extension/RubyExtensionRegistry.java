package org.asciidoctor.extension;

import java.io.InputStream;

/**
 * A registry for Ruby extensions.
 *
 * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby) using JRuby.
 * Use {@code org.asciidoctor.jruby.extension.RubyExtensionRegistry} instead, which is returned by
 * {@code asciidoctor.unwrap(AsciidoctorJRuby.class).rubyExtensionRegistry()}.
 * This interface will be removed from the API in AsciidoctorJ 4.0.
 */
@Deprecated
public interface RubyExtensionRegistry {

    RubyExtensionRegistry requireLibrary(String requiredLibrary);

    RubyExtensionRegistry loadClass(InputStream rubyClassStream);

    RubyExtensionRegistry preprocessor(String preprocessor);

    RubyExtensionRegistry postprocessor(String postprocessor);

    RubyExtensionRegistry docinfoProcessor(String docinfoProcessor);

    RubyExtensionRegistry includeProcessor(String includeProcessor);

    RubyExtensionRegistry treeprocessor(String treeProcessor);

    RubyExtensionRegistry block(String blockName, String blockProcessor);

    RubyExtensionRegistry block(String blockProcessor);

    RubyExtensionRegistry blockMacro(String blockName, String blockMacroProcessor);

    RubyExtensionRegistry blockMacro(String blockMacroProcessor);

    RubyExtensionRegistry inlineMacro(String blockName, String inlineMacroProcessor);

    RubyExtensionRegistry inlineMacro(String inlineMacroProcessor);
}
