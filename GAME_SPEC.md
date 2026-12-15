# Tic-Tac-Toe specification

## 1. The game

Tic-Tac-Toe is played on a **3×3** grid. The first player uses `P1`, displayed as `X`; the second uses `P2`, displayed as `O`. Empty cells are displayed as `.`.

A move is written with `Move.at(row, column)`. Both coordinates are integers from 0 to 2:

* row 0 is the top row;
* column 0 is the left column.

For example, `Move.at(0, 2)` means the top-right cell. The console asks for two numbers separated by a space: `0 2`.

## 2. Legal and illegal moves

A move is legal when:

* `0 <= row < 3` and `0 <= column < 3`; and
* the target cell is `EMPTY`.

It is illegal when a coordinate is outside the board or the cell is already occupied. An occupied cell must never be overwritten. The game loop treats an illegal move as a loss for the player who supplied it. The rules class only answers whether the move is legal; it does not print or stop the game.

## 3. Winning and drawing

A player wins with three of their marks in an uninterrupted line:

* one of the three rows;
* one of the three columns;
* the main diagonal, from top-left to bottom-right;
* the other diagonal, from top-right to bottom-left.

`result(board)` returns:

* `P1_WINS` if `P1` has a line;
* `P2_WINS` if `P2` has a line;
* `DRAW` if all nine cells are occupied and nobody has won;
* `ONGOING` otherwise.

Check wins before checking whether the board is full, so a win on the last free cell is reported correctly.

## 4. The AI you must write

`TicTacToeHeuristicPlayer` receives its own disc in its constructor. It must inspect the board without changing it.

For every free cell, try the move on `TicTacToeBoard.copy()`:

1. If the move makes your disc win, play it.
2. Otherwise, if the move would make the opponent win on the next turn, play it to block them.
3. Otherwise take the center if it is free.
4. Otherwise take a free corner.
5. If no corner is free, take any remaining free cell.

You do not need minimax or a search tree. The important point is to implement a strategy and prove its choices with tests.

## 5. Required tests

Make all supplied tests pass:

* `TicTacToeBoardTest` for the supplied board behavior;
* `TicTacToeRulesTest` for legal moves, rows, columns, diagonals, and draw;
* `TicTacToeHeuristicPlayerTest` for winning, blocking, and center preference.

Then add **two** tests of your choice:

* a win on the last free cell; and
* a complete game between your AI and `RandomGridPlayer`.

No other test classes or extensions are required.

## 6. Console demonstration

Run `arena.demo.TicTacToeConsoleMain`. Type row and column separated by a space, for example `0 0`, then `0 1`. The board is printed after every accepted move. The game ends with `P1_WINS`, `P2_WINS`, or `DRAW`.

Run `arena.demo.TicTacToeDemoMain` for an automatic game. It should print moves and a final result without waiting for input. The exact winner may vary if you change the opponent or random seed.
