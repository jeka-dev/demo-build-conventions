# Build-Convention Examples

This repository provides **build-conventions** for use with **JeKa**, published on Maven Central as
[`dev.jeka:convention-examples`](https://central.sonatype.com/artifact/dev.jeka/convention-examples).

A **build-convention** is a preconfigured `KBean` that encapsulates best practices and standard tasks for building, 
testing, and deploying applications according to a given structure or technology stack.

These conventions simplify project setup by providing ready-to-use build logic for common scenarios.

For example, a build convention can orchestrate tasks such as:
- Building a Spring Boot application and its optional frontend (e.g. Angular or React),
- Running static analysis (e.g. SonarQube),
- Deploying to a test environment,
- Performing functional/end-to-end tests,
- Promoting artifacts to a staging or production environment.

---

## Example: Spring Boot + ReactJS + SonarQube + End-to-End Tests

The convention defined in  
[`Convention.java`](jeka-src/dev/jeka/demo/conventions/springboot/reactjs/Convention.java)  
provides a build process for **Spring Boot** projects that optionally include a **ReactJS frontend**.

This convention automates the following:

- Compiles the Java backend and runs unit tests with code coverage.
- Builds and tests the ReactJS frontend (if present).
- Runs **SonarQube** analysis for both Java and JavaScript code.
- Produces a Spring Boot executable JAR that includes both backend and frontend assets.
- Optionally builds **Docker** and **native images**.

### Usage

To adopt this convention in your project, add the following lines to your `jeka.properties` file:

```properties
jeka.classpath=dev.jeka:convention-examples:<version>
@convention=on
```

Versions are named `<JeKa version>-<n>`: `0.11.39-2` is the second release built with JeKa 0.11.39. Take the latest
one built for the `jeka.version` of your project, as the convention brings the JeKa plugins (Spring Boot, Node.js,
SonarQube, JaCoCo) of the JeKa version that built it.

Show the options of the convention with `jeka convention: --doc`. Run a full CI build with `jeka build`.

These projects use it:
- [demo-build-conventions-consumer](https://github.com/jeka-dev/demo-build-conventions-consumer)
- [springboot-reactjs-using-template](https://github.com/jeka-dev/working-examples/tree/master/springboot-reactjs-using-template)

## Build This Repository

Prerequisites: none. The `./jeka` script downloads the JeKa version and the JDK set in `jeka.properties`.

```shell
./jeka pack                   # Creates the jar in jeka-output/
./jeka maven: publishLocal    # Publishes it in the local Maven repository of JeKa, to try it from a consumer
```

## How It Works

- [`jeka.properties`](jeka.properties): builds the code of `jeka-src` with the `jekasrc` KBean, and versions it from Git
  tags.
- [`jeka-src/META-INF/jeka-kbeans`](jeka-src/META-INF/jeka-kbeans): lists the KBeans of the jar. JeKa doesn't scan
  the jars of its classpath: a KBean not listed there is not found.
- The `@JkDep` annotations of `Convention.java` declare the JeKa plugins it needs: they become the dependencies of the
  published POM, with the version of the JeKa building it.
- [`jeka-src/_dev/Build.java`](jeka-src/_dev/Build.java): writes in the jar manifest the lowest JeKa version
  compatible with the jar, and the URL of [`breaking_versions.txt`](breaking_versions.txt), which lists the JeKa
  versions breaking each released version.
- A GitHub release creates the tag (e.g. `0.11.39-2`); the CI workflow then publishes this version on Maven Central.

## Links

- [Declare the KBeans of a plugin](https://jeka-dev.github.io/jeka/how-to/write-kbean/#declare-the-kbeans-of-a-plugin)
- [Official plugins](https://jeka-dev.github.io/jeka/reference/plugins/#official-plugins)
- [jekasrc KBean](https://jeka-dev.github.io/jeka/reference/kbeans-jekasrc/)
- [Properties](https://jeka-dev.github.io/jeka/reference/properties/)
