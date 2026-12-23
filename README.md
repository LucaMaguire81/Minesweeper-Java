# Minesweeper (Java, terminal)

[![CI](https://github.com/LucaMaguire81/Minesweeper-Java/actions/workflows/ci.yml/badge.svg)](https://github.com/LucaMaguire81/Minesweeper-Java/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Java 17](https://img.shields.io/badge/Java-17-blue.svg)](https://adoptium.net/)

A terminal implementation of the classic Minesweeper game, written in Java 17
with the [Lanterna](https://github.com/mabe02/lanterna) text UI library and a
clean Model-View-Controller split. It is played entirely with the keyboard.

## Sample output

Main menu (arrow keys to move, Enter to pick, or press `1`/`2`/`3`):

```
                          == MINESWEEPER ==

                     +---------------------------+
                     |                           |
                     |   > 1 - Play              |
                     |     2 - Difficulty        |
                     |     3 - Exit              |
                     |                           |
                     +---------------------------+
```

Mid-game, after the first dig and two flags:

```
                -+ A + B + C + D + E + F + G + H + I + J +
                 -+---+---+---+---+---+---+---+---+---+---+
               1  | F | a | a | 2 | Ø | Ø | Ø | 1 | a | a |  Flags-13/15
                 -+---+---+---+---+---+---+---+---+---+---+
               2  | a | a | a | 2 | Ø | Ø | Ø | 1 | a | a |  f - drop flag
                 -+---+---+---+---+---+---+---+---+---+---+
               3  | a | 2 | 1 | 1 | Ø | 1 | 1 | 1 | a | a |  d - dig
                 -+---+---+---+---+---+---+---+---+---+---+
               4  | a | 1 | Ø | Ø | Ø | 1 | a | a | a | a |
                 -+---+---+---+---+---+---+---+---+---+---+
               5  | a | 2 | 1 | Ø | Ø | 1 | 1 | 2 | a | a |
                 -+---+---+---+---+---+---+---+---+---+---+
               6  | a | a | 2 | Ø | Ø |[Ø]| Ø | 1 | a | a |
                 -+---+---+---+---+---+---+---+---+---+---+
               7  | a | a | 2 | Ø | 1 | 1 | 1 | 1 | a | a |
                 -+---+---+---+---+---+---+---+---+---+---+
               8  | a | a | 2 | 1 | 2 | a | a | a | a | a |
                 -+---+---+---+---+---+---+---+---+---+---+
               9  | a | a | a | a | a | a | a | a | a | a |
                 -+---+---+---+---+---+---+---+---+---+---+
               10 | a | a | a | a | a | a | a | a | a | F |
                 -+---+---+---+---+---+---+---+---+---+---+
```

`a` is a hidden cell, `F` a flagged cell, `Ø` an opened cell with no adjacent
mines, a digit the number of adjacent mines, and `[ ]` the cursor.

## Features

- **Keyboard play:** arrow keys move the cursor, `d` digs, `f` toggles a flag.
- **Safe first move:** mines are placed lazily after the first dig, never on
  the chosen cell or its eight neighbours.
- **Flood fill:** opening a cell with zero adjacent mines automatically reveals
  the connected empty region until it reaches numbered cells.
- **Flag limit:** the number of flags matches the number of mines; flags can be
  added and removed, and dug cells cannot be flagged.
- **Difficulty menu:** Easy, Medium and Hard selectable from the main menu.
- **Win and loss screens:** the game ends when every safe cell is open or when
  a mine is dug.

## Tech stack

- Java 17, built with Gradle (wrapper included).
- [Lanterna](https://github.com/mabe02/lanterna) 3.1.1 for the terminal UI.
- JUnit 5 for testing, JaCoCo for coverage, GitHub Actions for CI.

## How to run

Requires a JDK 17 or newer. The Gradle wrapper downloads Gradle itself.

```sh
git clone https://github.com/LucaMaguire81/Minesweeper-Java.git
cd Minesweeper-Java
./gradlew run
```

Use the arrow keys to move, `d` to dig, `f` to flag, and follow the on-screen
help.

## How to test

```sh
./gradlew test        # run the JUnit 5 suite (112 tests)
./gradlew build       # compile, test and generate the JaCoCo report
```

The coverage report is written to `build/reports/jacoco/test/html`.

## Project structure

```
src/main/java/
  control/   GameController, DifficultyController       (input handling / coordination)
  model/     Board, GameState, Casa, CasaNormal, Mina,  (pure game logic, no UI)
             DifficultyModel
  view/      GameTerminal (entry point), Menu,          (Lanterna rendering)
             GameView, DifficultyView
src/test/java/  JUnit 5 tests mirroring the same three packages
```

## Architecture

The code follows MVC:

- **Model** (`model`) holds the rules and state: `Board` owns the grid and mine
  placement, `GameState` enforces the turn rules (first move, dig, flag, win
  and loss) and `DifficultyModel` describes the difficulty presets. The model
  has no dependency on Lanterna, which is why it can be tested directly.
- **View** (`view`) renders the board, the menus and the end screen using
  Lanterna, and holds the entry point `GameTerminal`.
- **Control** (`control`) maps key presses to model actions
  (`GameController`, `DifficultyController`).

The cells use inheritance: `Casa` is the base class and `CasaNormal` and `Mina`
extend it, so the board can hold both through the `Casa` type. `Board` decides
which cells become mines when it places them.

## Design decisions and trade-offs

- **Randomness is isolated in `Board`.** Mine placement is the only source of
  non-determinism, so the tests that interact with it are written around the
  invariants (exactly 15 mines, the safe area around the first dig) rather than
  around a fixed layout.
- **Model free of UI.** Nothing under `model` imports Lanterna, which keeps the
  core logic fast to test; the view is exercised mostly through structural
  tests.
- **Keyboard-only UI.** A deliberate simplification over the mouse-driven
  original, which fits a terminal and keeps the view small.

### Known limitations

- **Board size is fixed at 10x10 with 15 mines.** The difficulty presets in
  `DifficultyModel` define other sizes, but the core loops in `Board` and
  `GameState` are hardcoded. Picking Easy or Hard therefore changes the flag
  count and the win threshold, but not the actual board: an inconsistency worth
  fixing. Parameterising the board is the first item under future work.
- **`DifficultyControllerTest` mirrors the controller logic** in a test helper
  instead of driving the real controller with a mocked `Screen`. This keeps the
  suite free of mocking dependencies at the cost of leaving `DifficultyController`
  itself lightly covered.
- **Cell classes are mostly data holders** (`Casa` and friends store state while
  the rules live in `Board`/`GameState`), a common and deliberate simplification
  in small MVC applications.

## Future work

- Parameterise `Board` so the difficulty presets actually change the board size
  and mine count.
- Undo, a timer and per-difficulty high scores.
- A key-binding map instead of the input `switch`, to follow the Open/Closed
  principle.

## Authors and credits

Developed as a group project for the **LDTS** (Software Design and Testing
Laboratory) course at FEUP, by:

- Lucas Tavares ([@LucaMaguire81](https://github.com/LucaMaguire81))
- Thomas Tuerlinckx
- Filipe Silva ([@FilipeSilva06](https://github.com/FilipeSilva06))

## License

Released under the [MIT License](LICENSE).
