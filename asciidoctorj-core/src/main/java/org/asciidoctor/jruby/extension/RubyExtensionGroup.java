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

@SuppressWarnings("deprecation")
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
    RubyExtensionGroup blockMacro(BlockMacroProcessor blockMacroProcessor);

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

    @Override
    RubyExtensionGroup requireRubyLibrary(String requiredLibrary);

    @Override
    RubyExtensionGroup loadRubyClass(InputStream rubyClassStream);

    @Override
    RubyExtensionGroup rubyPreprocessor(String preprocessor);

    @Override
    RubyExtensionGroup rubyPostprocessor(String postprocessor);

    @Override
    RubyExtensionGroup rubyDocinfoProcessor(String docinfoProcessor);

    @Override
    RubyExtensionGroup rubyIncludeProcessor(String includeProcessor);

    @Override
    RubyExtensionGroup rubyTreeprocessor(String treeProcessor);

    @Override
    RubyExtensionGroup rubyBlock(String blockName, String blockProcessor);

    @Override
    RubyExtensionGroup rubyBlock(String blockProcessor);

    @Override
    RubyExtensionGroup rubyBlockMacro(String blockName, String blockMacroProcessor);

    @Override
    RubyExtensionGroup rubyBlockMacro(String blockMacroProcessor);

    @Override
    RubyExtensionGroup rubyInlineMacro(String macroName, String inlineMacroProcessor);

    @Override
    RubyExtensionGroup rubyInlineMacro(String inlineMacroProcessor);

}
