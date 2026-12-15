package arena.demo;

import arena.engine.BoardView;
import arena.engine.CellState;

/** Text renderer for Tic-Tac-Toe. X is the first player and O the second. */
public final class ConsoleView {
    private ConsoleView() {
    }

    /** Prints row 0 (the top row) first. */
    public static void print(BoardView board) {
        for (int r = 0; r < board.rows(); r++) {
            printRow(board, r);
        }
    }

    private static void printRow(BoardView board, int row) {
        StringBuilder line = new StringBuilder();
        for (int c = 0; c < board.cols(); c++) {
            if (c > 0) {
                line.append(' ');
            }
            line.append(symbol(board.cellAt(row, c)));
        }
        System.out.println(line);
    }

    private static char symbol(CellState state) {
        switch (state) {
            case P1:
                return 'X';
            case P2:
                return 'O';
            default:
                return '.';
        }
    }
}
