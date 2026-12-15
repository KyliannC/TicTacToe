package arena.engine;

/**
 * A 3x3 Tic-Tac-Toe board. Row 0 is the top row and column 0 is the leftmost
 * column, which is also how the console asks for moves.
 */
public class TicTacToeBoard implements BoardView {
    private final CellState[][] cells = new CellState[3][3];

    public TicTacToeBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                cells[r][c] = CellState.EMPTY;
            }
        }
    }

    @Override
    public int rows() {
        return 3;
    }

    @Override
    public int cols() {
        return 3;
    }

    @Override
    public CellState cellAt(int row, int column) {
        return cells[row][column];
    }

    /** Places a mark on an empty cell. The rules decide whether the move is legal. */
    public void play(Move move, CellState disc) {
        int row = move.getRow();
        int column = move.getColumn();
        if (row < 0 || row >= 3 || column < 0 || column >= 3) {
            throw new IllegalArgumentException("cell outside the board: " + move);
        }
        if (cells[row][column] != CellState.EMPTY) {
            throw new IllegalStateException("cell already occupied: " + move);
        }
        cells[row][column] = disc;
    }

    public boolean isFull() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (cells[r][c] == CellState.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    public TicTacToeBoard copy() {
        TicTacToeBoard copy = new TicTacToeBoard();
        for (int r = 0; r < 3; r++) {
            System.arraycopy(cells[r], 0, copy.cells[r], 0, 3);
        }
        return copy;
    }
}
