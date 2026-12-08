package org.asciidoctor.java.api.extension;

import java.util.LinkedHashMap;
import java.util.Map;

import org.asciidoctor.ast.Document;
import org.asciidoctor.java.api.ast.NodeConverter;
import org.asciidoctor.extension.PreprocessorReader;

/**
 * The {@link PreprocessorReader} of the AsciidoctorJ API.
 */
public class PreprocessorReaderImpl extends ReaderImpl implements PreprocessorReader {

    public PreprocessorReaderImpl(org.asciidoctor.java.PreprocessorReader delegate) {
        super(delegate);
    }

    private org.asciidoctor.java.PreprocessorReader preprocessorReader() {
        return (org.asciidoctor.java.PreprocessorReader) delegate;
    }

    @Override
    public void pushInclude(String data, String file, String path, int lineNumber, Map<String, Object> attributes) {
        preprocessorReader().pushInclude(data, file, path, lineNumber,
                attributes == null ? null : new LinkedHashMap<>(attributes));
    }

    @Override
    public Document getDocument() {
        return NodeConverter.wrap(preprocessorReader().getDocument());
    }
}
