package org.asciidoctor.extension;

import org.asciidoctor.Asciidoctor;
import org.asciidoctor.Options;
import org.asciidoctor.ast.StructuralNode;
import org.asciidoctor.test.AsciidoctorInstance;
import org.asciidoctor.test.extension.AsciidoctorExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(AsciidoctorExtension.class)
public class WhenABlockProcessorDeclaresAContentModel {

    private static final String DOCUMENT = "[count]\n" +
            "----\n" +
            "first line\n" +
            "second line\n" +
            "----\n";

    @AsciidoctorInstance
    private Asciidoctor asciidoctor;

    public abstract static class AbstractLineCountBlockProcessor extends BlockProcessor {

        @Override
        public Object process(StructuralNode parent, Reader reader, Map<String, Object> attributes) {
            return createBlock(parent, "paragraph", "lines: " + reader.readLines().size());
        }
    }

    @Name("count")
    @Contexts(Contexts.LISTING)
    public static class LineCountBlockProcessor extends AbstractLineCountBlockProcessor {
    }

    @Name("count")
    @Contexts(Contexts.LISTING)
    @ContentModel(ContentModel.SKIP)
    public static class SkipBlockProcessor extends AbstractLineCountBlockProcessor {
    }

    @Name("count")
    @Contexts(Contexts.LISTING)
    @SuppressWarnings("deprecation")
    @org.asciidoctor.ast.ContentModel(org.asciidoctor.ast.ContentModel.SKIP)
    public static class DeprecatedSkipBlockProcessor extends AbstractLineCountBlockProcessor {
    }

    @Test
    public void should_process_the_block_without_a_content_model() {
        assertThat(convertWith(LineCountBlockProcessor.class)).contains("lines: 2");
    }

    @Test
    public void should_skip_the_block_with_the_content_model_of_the_annotation() {
        assertThat(convertWith(SkipBlockProcessor.class)).isEmpty();
    }

    @Test
    public void should_skip_the_block_with_the_content_model_of_the_deprecated_annotation_of_the_ast_package() {
        assertThat(convertWith(DeprecatedSkipBlockProcessor.class)).isEmpty();
    }

    private String convertWith(Class<? extends BlockProcessor> blockProcessor) {
        asciidoctor.getExtensionRegistry().block(blockProcessor);
        return asciidoctor.convert(DOCUMENT, Options.builder().standalone(false).build());
    }
}
