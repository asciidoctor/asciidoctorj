package org.asciidoctor.java;

import org.asciidoctor.Asciidoctor;
import org.asciidoctor.java.api.AsciidoctorJavaImpl;

/**
 * The {@link Asciidoctor} interface of the Java implementation (a pure Java port of Asciidoctor).
 *
 * <p>{@link Asciidoctor.Factory#create()} creates an instance of the implementation that is found on the classpath,
 * whereas {@link Factory#create()} always creates an instance of the Java implementation.
 */
public interface AsciidoctorJava extends Asciidoctor {

    /**
     * Factory for creating a new instance of the Java implementation of the {@link Asciidoctor} interface.
     */
    final class Factory {

        private Factory() {
        }

        /**
         * Creates a new instance of Asciidoctor.
         *
         * @return an Asciidoctor instance which uses the Java implementation.
         */
        public static AsciidoctorJava create() {
            return new AsciidoctorJavaImpl();
        }
    }
}
