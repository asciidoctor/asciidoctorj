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

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#requireRubyLibrary(String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup requireRubyLibrary(String requiredLibrary);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#loadRubyClass(InputStream)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup loadRubyClass(InputStream rubyClassStream);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyPreprocessor(String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyPreprocessor(String preprocessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyPostprocessor(String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyPostprocessor(String postprocessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyDocinfoProcessor(String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyDocinfoProcessor(String docinfoProcessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyIncludeProcessor(String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyIncludeProcessor(String includeProcessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyTreeprocessor(String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyTreeprocessor(String treeProcessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyBlock(String, String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyBlock(String blockName, String blockProcessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyBlock(String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyBlock(String blockProcessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyBlockMacro(String, String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyBlockMacro(String blockName, String blockMacroProcessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyBlockMacro(String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyBlockMacro(String blockMacroProcessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyInlineMacro(String, String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyInlineMacro(String macroName, String inlineMacroProcessor);

  /**
   * @deprecated Ruby extensions can only be registered with an implementation that embeds Asciidoctor (Ruby)
   * using JRuby. This method is removed from the API in AsciidoctorJ 4.0.
   * With the JRuby implementation, use {@code RubyExtensionGroup#rubyInlineMacro(String)} instead.
   * The group is created with {@code AsciidoctorJRuby#createGroup()}
   * (e.g., {@code asciidoctor.unwrap(AsciidoctorJRuby.class).createGroup()}).
   */
  @Deprecated
  ExtensionGroup rubyInlineMacro(String inlineMacroProcessor);
}
