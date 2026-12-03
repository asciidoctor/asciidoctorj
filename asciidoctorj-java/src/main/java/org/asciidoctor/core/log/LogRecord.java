package org.asciidoctor.core.log;

import org.asciidoctor.core.Logger.Severity;
import org.asciidoctor.core.Reader.Cursor;

/**
 * A message logged by the processor.
 *
 * @param severity the severity of the message
 * @param cursor the location in the source document the message refers to, or null
 * @param message the text of the message
 */
public record LogRecord(Severity severity, Cursor cursor, String message) {

    public LogRecord(Severity severity, String message) {
        this(severity, null, message);
    }

    // accessors named like the ones of AsciidoctorJ

    public Severity getSeverity() {
        return severity;
    }

    public Cursor getCursor() {
        return cursor;
    }

    public String getMessage() {
        return message;
    }
}
