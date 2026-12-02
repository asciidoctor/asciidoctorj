package org.asciidoctor.jruby.extension;

import org.asciidoctor.extension.BlockMacroProcessor;
import org.asciidoctor.extension.BlockProcessor;
import org.asciidoctor.extension.DocinfoProcessor;
import org.asciidoctor.extension.ExtensionGroup;
import org.asciidoctor.extension.IncludeProcessor;
import org.asciidoctor.extension.InlineMacroProcessor;
import org.asciidoctor.extension.Postprocessor;
import org.asciidoctor.extension.Preprocessor;
import org.asciidoctor.extension.Treeprocessor;

import java.io.InputStream;

/**
 * An {@link ExtensionGroup} that can also contain extensions written in Ruby, which only makes sense with an
 * implementation that embeds Asciidoctor (Ruby) using JRuby.
 * <p>
 * This interface declares the methods that register Ruby extensions ({@code requireRubyLibrary},
 * {@code loadRubyClass} and the {@code ruby*} methods), which are not part of {@link ExtensionGroup}.
 * The methods inherited from {@link ExtensionGroup} return a {@code RubyExtensionGroup}, so that Java and Ruby
 * extensions can be chained in the same group.
 *
 * @see org.asciidoctor.jruby.AsciidoctorJRuby#createGroup()
 * @see org.asciidoctor.jruby.AsciidoctorJRuby#createGroup(String)
 */
public interface RubyExtensionGroup extends ExtensionGroup {

    @Override
    RubyExtensionGroup docinfoProcessor(Class<? extends DocinfoProcessor> docInfoProcessor);

    @Override
    RubyExtensionGroup docinfoProcessor(DocinfoProcessor docInfoProcessor);

    @Override
    RubyExtensionGroup docinfoProcessor(String docInfoProcessor);

    @Override
    RubyExtensionGroup preprocessor(Class<? extends Preprocessor> preprocessor);

    @Override
    RubyExtensionGroup preprocessor(Preprocessor preprocessor);

    @Override
    RubyExtensionGroup preprocessor(String preprocessor);

    @Override
    RubyExtensionGroup postprocessor(String postprocessor);

    @Override
    RubyExtensionGroup postprocessor(Class<? extends Postprocessor> postprocessor);

    @Override
    RubyExtensionGroup postprocessor(Postprocessor postprocesor);

    @Override
    RubyExtensionGroup includeProcessor(String includeProcessor);

    @Override
    RubyExtensionGroup includeProcessor(Class<? extends IncludeProcessor> includeProcessor);

    @Override
    RubyExtensionGroup includeProcessor(IncludeProcessor includeProcessor);

    @Override
    RubyExtensionGroup treeprocessor(Treeprocessor treeprocessor);

    @Override
    RubyExtensionGroup treeprocessor(Class<? extends Treeprocessor> treeProcessor);

    @Override
    RubyExtensionGroup treeprocessor(String treeProcessor);

    @Override
    RubyExtensionGroup block(String blockName, String blockProcessor);

    @Override
    RubyExtensionGroup block(String blockProcessor);

    @Override
    RubyExtensionGroup block(String blockName, Class<? extends BlockProcessor> blockProcessor);

    @Override
    RubyExtensionGroup block(Class<? extends BlockProcessor> blockProcessor);

    @Override
    RubyExtensionGroup block(String blockName, BlockProcessor blockProcessor);

    @Override
    RubyExtensionGroup block(BlockProcessor blockProcessor);

    @Override
    RubyExtensionGroup blockMacro(String blockName, Class<? extends BlockMacroProcessor> blockMacroProcessor);

    @Override
    RubyExtensionGroup blockMacro(Class<? extends BlockMacroProcessor> blockMacroProcessor);

    @Override
    RubyExtensionGroup blockMacro(String blockName, String blockMacroProcessor);

    @Override
    RubyExtensionGroup blockMacro(String blockMacroProcessor);

    @Override
    RubyExtensionGroup blockMacro(String blockName, BlockMacroProcessor blockMacroProcessor);

    @Override
    RubyExtensionGroup blockMacro(BlockMacroProcessor blockMacroProcessor);

    @Override
    RubyExtensionGroup inlineMacro(String name, InlineMacroProcessor inlineMacroProcessor);

    @Override
    RubyExtensionGroup inlineMacro(InlineMacroProcessor inlineMacroProcessor);

    @Override
    RubyExtensionGroup inlineMacro(String name, Class<? extends InlineMacroProcessor> inlineMacroProcessor);

    @Override
    RubyExtensionGroup inlineMacro(Class<? extends InlineMacroProcessor> inlineMacroProcessor);

    @Override
    RubyExtensionGroup inlineMacro(String name, String inlineMacroProcessor);

    @Override
    RubyExtensionGroup inlineMacro(String inlineMacroProcessor);

    /**
     * Loads the given Ruby library (gem) when the group is registered.
     */
    RubyExtensionGroup requireRubyLibrary(String requiredLibrary);

    /**
     * Loads the given Ruby file inside the Ruby runtime.
     */
    RubyExtensionGroup loadRubyClass(InputStream rubyClassStream);

    /**
     * Adds a preprocessor written in Ruby to the group.
     */
    RubyExtensionGroup rubyPreprocessor(String preprocessor);

    /**
     * Adds a postprocessor written in Ruby to the group.
     */
    RubyExtensionGroup rubyPostprocessor(String postprocessor);

    /**
     * Adds a docinfo processor written in Ruby to the group.
     */
    RubyExtensionGroup rubyDocinfoProcessor(String docinfoProcessor);

    /**
     * Adds an include processor written in Ruby to the group.
     */
    RubyExtensionGroup rubyIncludeProcessor(String includeProcessor);

    /**
     * Adds a tree processor written in Ruby to the group.
     */
    RubyExtensionGroup rubyTreeprocessor(String treeProcessor);

    /**
     * Adds a block processor written in Ruby to the group.
     */
    RubyExtensionGroup rubyBlock(String blockName, String blockProcessor);

    /**
     * Adds a block processor written in Ruby to the group.
     */
    RubyExtensionGroup rubyBlock(String blockProcessor);

    /**
     * Adds a block macro processor written in Ruby to the group.
     */
    RubyExtensionGroup rubyBlockMacro(String blockName, String blockMacroProcessor);

    /**
     * Adds a block macro processor written in Ruby to the group.
     */
    RubyExtensionGroup rubyBlockMacro(String blockMacroProcessor);

    /**
     * Adds an inline macro processor written in Ruby to the group.
     */
    RubyExtensionGroup rubyInlineMacro(String macroName, String inlineMacroProcessor);

    /**
     * Adds an inline macro processor written in Ruby to the group.
     */
    RubyExtensionGroup rubyInlineMacro(String inlineMacroProcessor);

}
