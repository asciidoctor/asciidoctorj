package org.asciidoctor.extension;


import java.io.InputStream;

/**
 * An ExtensionGroup allows to collectively register and unregister extensions.
 * All extensions are registered lazily and are not effective before a call to {@link #register()}.
 *
 * <p>Example:
 * <code><pre>
 * ExtensionGroup group = asciidoctor.createGroup();
 * group.block(myBlock).preprocessor(mypreprocessor);
 *
 * // Convert with extensions
 * group.register();
 * asciidoctor.convert(...);
 * group.unregister();
 *
 * // Convert without extensions
 * asciidoctor.convert(...);
 * </pre></code></p>
 */
public interface ExtensionGroup {

  void register();

  void unregister();

  ExtensionGroup docinfoProcessor(Class<? extends DocinfoProcessor> docInfoProcessor);
  ExtensionGroup docinfoProcessor(DocinfoProcessor docInfoProcessor);
  ExtensionGroup docinfoProcessor(String docInfoProcessor);

  ExtensionGroup preprocessor(Class<? extends Preprocessor> preprocessor);
  ExtensionGroup preprocessor(Preprocessor preprocessor);
  ExtensionGroup preprocessor(String preprocessor);

  ExtensionGroup postprocessor(String postprocessor);
  ExtensionGroup postprocessor(Class<? extends Postprocessor> postprocessor);
  ExtensionGroup postprocessor(Postprocessor postprocesor);

  ExtensionGroup includeProcessor(String includeProcessor);
  ExtensionGroup includeProcessor(Class<? extends IncludeProcessor> includeProcessor);
  ExtensionGroup includeProcessor(IncludeProcessor includeProcessor);

  ExtensionGroup treeprocessor(Treeprocessor treeprocessor);
  ExtensionGroup treeprocessor(Class<? extends Treeprocessor> treeProcessor);
  ExtensionGroup treeprocessor(String treeProcessor);

  ExtensionGroup block(String blockName, String blockProcessor);
  ExtensionGroup block(String blockProcessor);
  ExtensionGroup block(String blockName, Class<? extends BlockProcessor> blockProcessor);
  ExtensionGroup block(Class<? extends BlockProcessor> blockProcessor);
  ExtensionGroup block(String blockName, BlockProcessor blockProcessor);
  ExtensionGroup block(BlockProcessor blockProcessor);

  ExtensionGroup blockMacro(String blockName, Class<? extends BlockMacroProcessor> blockMacroProcessor);
  ExtensionGroup blockMacro(Class<? extends BlockMacroProcessor> blockMacroProcessor);
  ExtensionGroup blockMacro(String blockName, String blockMacroProcessor);
  ExtensionGroup blockMacro(String blockMacroProcessor);
  ExtensionGroup blockMacro(BlockMacroProcessor blockMacroProcessor);

  ExtensionGroup inlineMacro(InlineMacroProcessor inlineMacroProcessor);
  ExtensionGroup inlineMacro(String name, Class<? extends InlineMacroProcessor> inlineMacroProcessor);
  ExtensionGroup inlineMacro(Class<? extends InlineMacroProcessor> inlineMacroProcessor);
  ExtensionGroup inlineMacro(String name, String inlineMacroProcessor);
  ExtensionGroup inlineMacro(String inlineMacroProcessor);

  /** @deprecated Use {@code RubyExtensionGroup#requireRubyLibrary(String)}. */
  @Deprecated
  ExtensionGroup requireRubyLibrary(String requiredLibrary);

  /** @deprecated Use {@code RubyExtensionGroup#loadRubyClass(InputStream)}. */
  @Deprecated
  ExtensionGroup loadRubyClass(InputStream rubyClassStream);

  /** @deprecated Use {@code RubyExtensionGroup#rubyPreprocessor(String)}. */
  @Deprecated
  ExtensionGroup rubyPreprocessor(String preprocessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyPostprocessor(String)}. */
  @Deprecated
  ExtensionGroup rubyPostprocessor(String postprocessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyDocinfoProcessor(String)}. */
  @Deprecated
  ExtensionGroup rubyDocinfoProcessor(String docinfoProcessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyIncludeProcessor(String)}. */
  @Deprecated
  ExtensionGroup rubyIncludeProcessor(String includeProcessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyTreeprocessor(String)}. */
  @Deprecated
  ExtensionGroup rubyTreeprocessor(String treeProcessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyBlock(String, String)}. */
  @Deprecated
  ExtensionGroup rubyBlock(String blockName, String blockProcessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyBlock(String)}. */
  @Deprecated
  ExtensionGroup rubyBlock(String blockProcessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyBlockMacro(String, String)}. */
  @Deprecated
  ExtensionGroup rubyBlockMacro(String blockName, String blockMacroProcessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyBlockMacro(String)}. */
  @Deprecated
  ExtensionGroup rubyBlockMacro(String blockMacroProcessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyInlineMacro(String, String)}. */
  @Deprecated
  ExtensionGroup rubyInlineMacro(String macroName, String inlineMacroProcessor);

  /** @deprecated Use {@code RubyExtensionGroup#rubyInlineMacro(String)}. */
  @Deprecated
  ExtensionGroup rubyInlineMacro(String inlineMacroProcessor);
}
