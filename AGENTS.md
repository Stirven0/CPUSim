# CPUSim — agent guide (2026 branch)

## Project

Java 25 desktop app (JavaFX 25). Multi-module Gradle 9.6.1 project with one submodule (`app/`). Branch `2026` (migration from original Java 8 / Gradle 2.14 / single-module).

## Entry point

`cpusim.Main` in `app/src/main/java/cpusim/Main.java`. Supports `-m <machine.cpu> -t <program.a> -c` for CLI mode (no GUI).

## Build & run

```sh
./gradlew build                       # compile + test + jar
./gradlew run                         # launch GUI
java -jar app/build/libs/CPUSim-*.jar # run JAR directly
```

Always use the wrapper (`./gradlew`), not system `gradle`.

## Tests

One test: `app/src/test/java/IncrementTest.java`. JUnit 4.
Test resources in `app/src/test/resources/`.

## Known compile quirks (JDK 25)

Several files use wildcard imports (`import cpusim.model.*`, `import cpusim.model.microinstruction.*`) that clash with JDK 25 classes (`IO`, `Module`). Fix by replacing with explicit imports or fully qualified names in the offending expressions.

## Dependencies

ReactFX 2.0-M6, UndoFX 2.1.1, RichTextFX 0.11.7, Guava 33.6.0-jre.

## No lint / format / CI / pre-commit

None configured. No code generation or migration tooling.

## Localization

`app/src/main/resources/cpusim/bundle_en.properties` (English) and `bundle_ch.properties` (Chinese, incomplete — contains `???` placeholders).

## Build config

- JavaFX via `org.openjfx.javafxplugin` 0.1.0 (not the defunct Bintray plugin)
- `application` plugin with `mainClass = 'cpusim.Main'`
- `pluginManagement` block in `settings.gradle`
- `gradle.properties` enables configuration cache, parallel, and verbose console
