# Rules for agents

These rules come from the architecture decisions in `specs/decisions/`. Read the decision before you make a change that it covers.

## Architecture decisions ([0001](specs/decisions/0001-record-architecture-decisions.adoc))

- Each decision is one file in `specs/decisions/`, named `NNNN-short-title.adoc`.
- Do not edit an accepted decision, except to set its status to `Superseded by NNNN`.
- A change of the package structure adds a decision (or supersedes one) and updates this file in the same pull request.
- If a change does not agree with a decision, stop and propose a new decision.

## Packages of the Java implementation ([0002](specs/decisions/0002-package-architecture-of-the-java-implementation.adoc))

`asciidoctorj-java` has two layers. The port of Asciidoctor (Ruby) is in `org.asciidoctor.java` and its subpackages `converter`, `extension` and `syntaxhighlighter`. The adapters, which implement the AsciidoctorJ API on top of the port, are in `org.asciidoctor.java.api`.

- The port does not import a type of `asciidoctorj-api` or of `org.asciidoctor.java.api`. `AsciidoctorJava` is the only exception.
- A class of the port that has a Ruby counterpart has the name of the Ruby class and the package of its Ruby file. A file of `lib/asciidoctor/` corresponds to the root of `org.asciidoctor.java`.
- A class that gives a type to a Ruby symbol, hash or array goes next to the class of the port that owns the concept.
- An implementation detail with no Ruby counterpart goes to `org.asciidoctor.java.internal`.
- An adapter goes to the subpackage of `org.asciidoctor.java.api` that has the name of the package of the API (`ast`, `converter`, `extension`, `log`, `syntaxhighlighter`).
- Do not add a class to the port that duplicates a type of `asciidoctorj-api`.
- Do not create a subpackage in the port that has no counterpart in `lib/asciidoctor/`, except `internal`.
- Do not add a class to `org.asciidoctor.jruby` in `asciidoctorj-java`.
- Do not change the packages of the JRuby module (`asciidoctorj-jruby`) as part of a change of the Java implementation.
- Do not move or rename a package without a new decision.
