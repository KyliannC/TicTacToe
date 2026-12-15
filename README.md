# Mini-project: Tic-Tac-Toe

**Advanced Programming — individual project — two weeks**

## Your assignment

Finish the Tic-Tac-Toe game in this project. This is the assignment for students working alone. There is no custom game or alternative topic to submit.

The game loop, the 3×3 board, the console display, and simple automatic opponents are supplied. You have **two programming tasks**:

1. Complete the rules in `TicTacToeRules`.
2. Complete the small AI in `TicTacToeHeuristicPlayer`.

Then make the tests and console demonstrations work. Start with **`GAME_SPEC.md`**, then read **`CODE_GUIDE.md`**.

## What you must deliver

* **Rules:** legal cells, wins in rows/columns/diagonals, and a draw when the board is full without a winner.
* **AI:** immediate win, immediate block, then center and corner preference.
* **Demonstrations:**
  * `arena.demo.TicTacToeConsoleMain`: a person plays against the computer.
  * `arena.demo.TicTacToeDemoMain`: two automatic players play without keyboard input.
* **Tests:** all supplied tests pass, plus the small set of additional cases listed in `GAME_SPEC.md`.
* **Report:** use `REPORT_TEMPLATE.md` (maximum 2 pages).

There is **no Builder, database, JSON export, rule inspector, or graphical interface** to implement in this individual project. The Builder is part of the Connect-Four group project instead.

## Two-week plan

* **Days 1–3:** read the specification and supplied classes; implement and test the rules.
* **Days 4–7:** implement the AI and its tests; play a complete game.
* **Week 2:** add the listed edge cases, review the code, and write the short report.

If you have less time, finish the rules first. A complete, tested game is the main objective.

## Implementation rules

* Java is the default. Kotlin is accepted: the supplied Java classes can be called from Kotlin, but you must configure your own Kotlin Maven build and keep `.\mvnw.cmd test` working.
* Keep the game in the console. No graphical library is needed.
* Do not rewrite the supplied game loop or board. The useful work is in the rules and the player strategy.
* AI tools may be used as tutors. You must be able to explain everything you submit and declare their use in the report.

## Evaluation

* **Repository and tests — 40 points.** Required behavior is implemented and the Maven tests pass.
* **Report — 30 points.** Clear explanation of your rules, AI, tests, and demonstration.
* **Demonstration and follow-up questions — 20 points.** The teacher runs the console demonstration. Any follow-up questions are sent to you online.
* **AI statement — 10 points.** Your declaration and your explanations are consistent.

A project that does not compile or whose tests fail loses the corresponding repository marks. The teacher will not repair the project while running the demonstration.
