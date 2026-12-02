package org.asciidoctor.log;

import org.asciidoctor.ast.Cursor;

/**
 * Description of an specific event occurred during conversion.
 */
public class LogRecord {

    private final Severity severity;

    private Cursor cursor;

    private final String message;

    private String sourceFileName;

    private String sourceMethodName;

    public LogRecord(Severity severity, String message) {
        this.severity = severity;
        this.message = message;
    }

    public LogRecord(Severity severity, Cursor cursor, String message) {
        this.severity = severity;
        this.cursor = cursor;
        this.message = message;
    }

    /**
     * @deprecated The source file name and the source method name are extracted from the Ruby backtrace,
     * which only makes sense with an implementation that embeds Asciidoctor (Ruby) using JRuby.
     * Use {@link #LogRecord(Severity, Cursor, String)} instead.
     */
    @Deprecated
    public LogRecord(Severity severity, Cursor cursor, String message, String sourceFileName, String sourceMethodName) {
        this.severity = severity;
        this.cursor = cursor;
        this.message = message;
        this.sourceFileName = sourceFileName;
        this.sourceMethodName = sourceMethodName;
    }

    /**
     * @return Severity level of the current record.
     */
    public Severity getSeverity() {
        return severity;
    }

    /**
     * @return Information about the location of the event.
     */
    public Cursor getCursor() {
        return cursor;
    }

    /**
     * @return Descriptive message about the event.
     */
    public String getMessage() {
        return message;
    }

    /**
     * @return The value <code>&lt;script&gt;</code>. For the source filename use {@link Cursor#getFile()} obtained with the {@link #getCursor()} method.
     * @deprecated This value is extracted from the Ruby backtrace, which only makes sense with an implementation
     * that embeds Asciidoctor (Ruby) using JRuby.
     * Use {@link #getCursor()} to get the location of the event instead (e.g., {@link Cursor#getFile()}).
     */
    @Deprecated
    public String getSourceFileName() {
        return sourceFileName;
    }

    /**
     * @return The Asciidoctor Ruby engine method used to convert the file; <code>convertFile</code> or <code>convert</code> whether you are converting a File or a String.
     * @deprecated This value is extracted from the Ruby backtrace, which only makes sense with an implementation
     * that embeds Asciidoctor (Ruby) using JRuby.
     * There is no replacement. Use {@link #getCursor()} to get the location of the event.
     */
    @Deprecated
    public String getSourceMethodName() {
        return sourceMethodName;
    }
}
