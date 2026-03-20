# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run

This is a NetBeans-managed Java project using Apache Ant.

```bash
# Compile
ant compile

# Build JAR (dist/WhackAMole.jar)
ant jar

# Run
ant run

# Clean build artifacts
ant clean
```

Alternatively, open in NetBeans IDE which handles build/run natively.

## Architecture

- **`src/whackamole/WhackAMole.java`** — Entry point. Instantiates and shows `MainFrame` on the Event Dispatch Thread.
- **`src/whackamole/MainFrame.java`** — Main application window (`JFrame`). All game UI lives here. Its layout is also defined in `MainFrame.form` (NetBeans visual form editor).

The project uses Java Swing only — no external dependencies. Java 24, UTF-8 source encoding.

## Key Details

- The `MainFrame.form` file is a NetBeans GUI Builder file. If you edit `MainFrame.java` directly (rather than through the NetBeans designer), avoid modifying the `// <editor-fold>` generated sections — they are overwritten by the form editor.
- The game logic is currently unimplemented. `WhackAMole.java` has a TODO stub and `MainFrame` is a bare 400×300 window.
