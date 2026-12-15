package arena.engine;

/**
 * The rules of Tic-Tac-Toe.
 *
 * A legal move is inside the 3x3 board and targets an empty cell.
 * A player wins with three marks in a row, column, or diagonal. If all nine
 * cells are occupied without a winner, the game is a draw.
 */
public class TicTacToeRules implements Rules {

    private static final int SIZE = 3;

    @Override
    public boolean isLegalMove(BoardView board, Move move) {
        int row = move.getRow();
        int column = move.getColumn();
        if (row < 0 || row >= SIZE || column < 0 || column >= SIZE) {
            return false;
        }
        return board.cellAt(row, column) == CellState.EMPTY;
    }

    @Override
    public GameResult result(BoardView board) {
        // Wins are checked first: a win on the last free cell is not a draw.
        if (hasWon(board, CellState.P1)) {
            return GameResult.P1_WINS;
        }
        if (hasWon(board, CellState.P2)) {
            return GameResult.P2_WINS;
        }
        return isFull(board) ? GameResult.DRAW : GameResult.ONGOING;
    }

    /** True if the given player owns a complete row, column or diagonal. */
    private boolean hasWon(BoardView board, CellState player) {
        for (int i = 0; i < SIZE; i++) {
            if (sameDisc(board, player, i, 0, i, 1, i, 2)      // row i
                    || sameDisc(board, player, 0, i, 1, i, 2, i)) { // column i
                return true;
            }
        }
        return sameDisc(board, player, 0, 0, 1, 1, 2, 2)        // main diagonal
                || sameDisc(board, player, 0, 2, 1, 1, 2, 0);   // anti-diagonal
    }

    /** True if the three given cells all contain the given player's disc. */
    private boolean sameDisc(BoardView board, CellState player,
                             int r1, int c1, int r2, int c2, int r3, int c3) {
        return board.cellAt(r1, c1) == player
                && board.cellAt(r2, c2) == player
                && board.cellAt(r3, c3) == player;
    }

    private boolean isFull(BoardView board) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (board.cellAt(r, c) == CellState.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }
}
