# Code guide — Tic-Tac-Toe

## 1. Read the code in this order

1. `arena.engine.Game`
2. `arena.engine.TicTacToeBoard`
3. `arena.engine.TicTacToeGame`
4. `arena.engine.TicTacToeRules`
5. `arena.players.TicTacToeHeuristicPlayer`
6. `arena.demo.TicTacToeConsoleMain` and `arena.demo.TicTacToeDemoMain`
7. The corresponding tests

You should not need to change the game loop or the board.

## 2. What each file does

| File | Status | Your work |
|---|---|---|
| `engine/Game.java` | Supplied | Read `play`: ask for a move, check it, apply it, check the result, alternate players. |
| `engine/BoardView.java` | Supplied interface | Read-only view used by players to inspect cells. |
| `engine/CellState.java` | Supplied enum | `EMPTY`, `P1`, `P2`. The console displays them as `X` and `O`. |
| `engine/Move.java` | Supplied | Use `Move.at(row, column)`, not `Move.drop`. |
| `engine/GameResult.java` | Supplied enum | `ONGOING`, `P1_WINS`, `P2_WINS`, `DRAW`. |
| `engine/TicTacToeBoard.java` | Supplied | Stores the 3×3 grid, places marks, checks fullness, and creates copies. |
| `engine/TicTacToeGame.java` | Supplied | Connects the board and rules to `Game`. |
| `engine/TicTacToeRules.java` | **Student task** | Implement `isLegalMove` and `result`. |
| `engine/Player.java` | Supplied interface | Every player implements `name()` and `chooseMove(board)`. |
| `players/RandomGridPlayer.java` | Supplied | Chooses a random empty cell. |
| `players/FirstValidGridPlayer.java` | Supplied | Chooses the first empty cell, row by row. |
| `players/GridConsolePlayer.java` | Supplied | Reads a human's row and column. |
| `players/TicTacToeHeuristicPlayer.java` | **Student task** | Implement the AI described in `GAME_SPEC.md`. |
| `demo/ConsoleView.java` | Supplied | Prints the 3×3 board with `X`, `O`, and `.`. |
| `demo/TicTacToeConsoleMain.java` | Supplied demo | Human versus computer. |
| `demo/TicTacToeDemoMain.java` | Supplied demo | Automatic game with no keyboard input. |

There are no configuration, database, JSON, or graphical-interface tasks in this individual project.

## 3. Where the design patterns are

Only two patterns matter here:

* **Template Method:** `Game.play` is the fixed skeleton. `TicTacToeGame` supplies the board, rules, and move application.
* **Strategy:** `Player` is the strategy interface. The random, first-valid, and heuristic players can be exchanged without changing the game loop.

You do not need to add another pattern to make the project look more advanced.

## 4. Suggested implementation order

### Step 1: make the rules work

Run:

```powershell
.\mvnw.cmd -Dtest=TicTacToeRulesTest test
```

Implement `isLegalMove` first. Then write a helper that checks whether three given cells contain the same disc. Use it for rows, columns, and the two diagonals. Finish with the full-board draw.

### Step 2: write the AI

Run:

```powershell
.\mvnw.cmd -Dtest=TicTacToeHeuristicPlayerTest test
```

Write a helper that tries one move on a board copy and checks the result. Use it for your disc and for the opponent. Only use the real board to read cells.

### Step 3: run the whole project

```powershell
.\mvnw.cmd test
.\mvnw.cmd -q compile
java -cp target/classes arena.demo.TicTacToeDemoMain
java -cp target/classes arena.demo.TicTacToeConsoleMain
```

The first command must be green. The automatic demo should finish without input. The console demo should print a board after every move.

## 5. Tests and common mistakes

The supplied tests intentionally fail in the starter because the student methods are empty. Do not delete them or change their expected values to make them pass.

Common mistakes:

* using `Move.drop` instead of `Move.at`;
* checking rows and columns but forgetting one diagonal;
* checking for a draw before checking a win on the last move;
* modifying the real board during AI trial moves;
* accepting an occupied cell because only the coordinates were checked.

If the demo throws `UnsupportedOperationException: TODO`, a required student method is still empty. If it waits for input, you launched `TicTacToeConsoleMain` rather than `TicTacToeDemoMain`.
