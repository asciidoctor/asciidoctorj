package org.asciidoctor.java;

import org.asciidoctor.Asciidoctor;
import org.asciidoctor.Options;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AsciidoctorJavaTest {

    @Test
    void should_create_an_instance_of_the_java_implementation() {
        AsciidoctorJava asciidoctor = AsciidoctorJava.Factory.create();

        String html = asciidoctor.convert("Hello, *World*!", Options.builder().build());

        assertThat(html).contains("<strong>World</strong>");
    }

    @Test
    void should_create_a_new_instance_on_each_call() {
        assertThat(AsciidoctorJava.Factory.create()).isNotSameAs(AsciidoctorJava.Factory.create());
    }

    @Test
    void should_be_the_implementation_registered_as_a_service() {
        Asciidoctor asciidoctor = Asciidoctor.Factory.create();

        assertThat(asciidoctor).isInstanceOf(AsciidoctorJava.class);
    }
}
