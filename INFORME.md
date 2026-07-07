# Informe CPUSim — migración y máquina personalizada

## Resumen

CPUSim (fork de Dale Skrien, 2001) es un simulador educativo de CPU escrito en Java.
Se migró de Java 8 / Gradle 2.x a Java 25 / JavaFX 25 / Gradle 9.6.1.
Arquitectura: `aarch64` (ARM64). Entorno headless (sin monitor).

---

## 1. Correcciones realizadas

### 1.1 Wildcard imports incompatibles con JDK 25

JDK 25 introdujo clases `java.lang.Module` y `java.lang.IO` que entran en conflicto
con los wildcard imports `import cpusim.model.*` y `import cpusim.model.microinstruction.*`.

**Archivos corregidos** (wildcard → imports explícitos):

| Archivo | Cambio |
|---------|--------|
| `app/src/main/java/cpusim/gui/HexKeyboard.java` | `cpusim.model.*` → imports explícitos |
| `app/src/main/java/cpusim/gui/HexDisplay.java` | `cpusim.model.*` → imports explícitos |
| `app/src/main/java/cpusim/gui/MICROInstructionCell.java` | `cpusim.model.microinstruction.*` → imports explícitos |
| `app/src/main/java/cpusim/gui/AssemblerCodeArea.java` | `cpusim.model.*` y `cpusim.model.microinstruction.*` → imports explícitos |
| `app/src/main/java/cpusim/gui/MachineCodeArea.java` | `cpusim.model.*` y `cpusim.model.microinstruction.*` → imports explícitos |

**Antes:** `import cpusim.model.*;`  
**Después:** `import cpusim.model.Machine;` etc.

Quedan wildcards no conflictivos: `cpusim.util.*` (6 archivos) y `cpusim.*` (1 archivo).

### 1.2 GUIMain.java — IndexOutOfBoundsException

`GUIMain.java` asumía que `getParameters().getRaw()` tenía al menos 1 elemento.
Con 0 parámetros, `get(0)` lanzaba `IndexOutOfBoundsException`.

**Antes:**
```java
String machineFileName = getParameters().getRaw().get(0);
String textFileName = getParameters().getRaw().get(1);
```

**Después:**
```java
String machineFileName = params.isEmpty() ? "" : params.get(0);
String textFileName = params.size() < 2 ? "" : params.get(1);
```

### 1.3 Dependencia JUnit 4 faltante

`build.gradle` no incluía JUnit 4 como dependencia de test.
Se agregó:

```groovy
testImplementation 'junit:junit:4.13.2'
```

---

## 2. Construcción y pruebas

Todos estos comandos se ejecutan desde `/home/CPUSim`.

```sh
./gradlew build          # Compila + test + jar  →  BUILD SUCCESSFUL
./gradlew test           # Tests (JUnit 4)       →  1 test passed
```

### 2.1 Prueba con máquina existente (Wombat1)

```sh
java --module-path <javafx-jars> --add-modules javafx.base,javafx.graphics,javafx.controls \
  -jar app/build/libs/app-4.0.2.jar \
  -m app/src/test/resources/Wombat1.cpu \
  -t app/src/test/resources/W1-0.a -c
```

Resultado: `5+10=15`, `10+20=30`.

### 2.2 Prueba con TinyCPU (máquina personalizada)

```sh
java --module-path <javafx-jars> --add-modules javafx.base,javafx.graphics,javafx.controls \
  -jar app/build/libs/app-4.0.2.jar \
  -m app/src/test/resources/TinyCPU.cpu \
  -t app/src/test/resources/tiny.a -c
```

Entrada: `5\n10\n20\n30\n` → Salida: `15`, `50`. ✓

---

## 3. Máquina personalizada: TinyCPU

### 3.1 Especificación

| Componente | Detalle |
|------------|---------|
| Word | 8 bits |
| Direccionamiento | 4 bits (16 direcciones) |
| Registros | pc(4), acc(8), ir(8), mar(4), mdr(8), status(1) |
| RAM | 16 bytes, cellSize=1 |
| Formato instrucción | `[op:4][addr:4]` (op en LSB, addr en MSB) |

### 3.2 Juego de instrucciones

| Opcode | Nombre | Formato | Acción |
|--------|--------|---------|--------|
| 0 | stop | op unused | halt |
| 1 | load | op addr | acc ← mem[addr] |
| 2 | store | op addr | mem[addr] ← acc |
| 3 | add | op addr | acc ← acc + mem[addr] |
| 4 | input | op unused | leer entero → acc |
| 5 | output | op unused | escribir acc → consola |
| 6 | jump | op addr | pc ← addr |
| 7 | jmpz | op addr | si acc==0, pc ← addr |

### 3.3 Programa de prueba

```asm
; tiny.a — lee pares de enteros y suma cada par
loop:  input
       store num1
       input
       add  num1
       output
       jump loop
num1:  .data 1 0
```

### 3.4 Archivos creados

- `app/src/test/resources/TinyCPU.cpu` — definición de la máquina
- `app/src/test/resources/tiny.a` — programa de prueba

---

## 4. Notas técnicas

### JavaFX requerido incluso en CLI

El modelo de CPUSim usa propiedades JavaFX (`SimpleStringProperty`, etc.)
en clases como `cpusim.model.Module`, por lo que JavaFX debe estar en
el module path incluso en modo `-c` (CLI). No se puede usar un
`java -jar` simple sin `--module-path`.

### Sin GUI en aarch64 headless

El JavaFX 25 para linux-aarch64 tiene una incompatibilidad preexistente
con Xvfb (error crítico de GTK/GDK). La GUI no puede renderizarse en
este entorno. El modo CLI funciona correctamente.

### IDs en TinyCPU.cpu

Se usaron IDs legibles (sin sufijos hash) como `regPC`, `microAdd`, etc.
Esto es compatible con el formato XML del DTD de CPUSim (IDs únicos).

---

## 5. Estado final

- [x] Compilación: BUILD SUCCESSFUL
- [x] Tests: 1 passed
- [x] CLI Wombat1: funcional (5+10=15, 10+20=30)
- [x] CLI TinyCPU: funcional (5+10=15, 20+30=50)
- [ ] GUI: no disponible en este entorno (aarch64 + Xvfb)
