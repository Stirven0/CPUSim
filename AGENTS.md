# CPUSim — agent guide

## Project

Java 8 desktop app (JavaFX). Single-module Gradle 2.14 project. Not a monorepo.

## Entry point

`cpusim.Main` in `src/main/java/cpusim/Main.java`. Supports `-m <machine.cpu> -t <program.a> -c` for CLI mode (no GUI).

## Build & run

```sh
./gradlew dist                        # build distribution JAR
java -jar ./build/libs/CPUSim-*.jar   # launch GUI
```

Always use the wrapper (`./gradlew`), not system `gradle`.

## Tests

One test: `src/test/IncrementTest.java`. JUnit 4.

**Critical quirk:** test file is at `src/test/` (not `src/test/java/`). `./gradlew test` will not discover it without test source set reconfiguration or moving the file.

## Known build fragility

The JavaFX plugin is loaded from a defunct Bintray URL (`http://dl.bintray.com/content/shemnon/javafx-gradle/0.4.0/javafx.plugin`). Bintray shut down in 2021. You may need to substitute the plugin source or build outside Gradle.

## Dependencies

ReactFX 2.0-M4, UndoFX 1.1.1, RichTextFX 0.6.9, Guava 19.0.

## No lint / format / CI / pre-commit

None configured. No code generation or migration tooling.

## Localization

`src/main/resources/cpusim/bundle_en.properties` (English) and `bundle_ch.properties` (Chinese, incomplete — contains `???` placeholders).

## Test resources

Machine definitions (`.cpu`), assembly programs (`.a`), and test data live in `src/test/resources/`.
