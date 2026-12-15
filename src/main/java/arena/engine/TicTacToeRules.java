package arena.engine;

/**
 * STUDENT TASK — the rules of Tic-Tac-Toe.
 *
 * A legal move is inside the 3x3 board and targets an empty cell.
 * A player wins with three marks in a row, column, or diagonal. If all nine
 * cells are occupied without a winner, the game is a draw.
 */
public class TicTacToeRules implements Rules {

    @Override
    public boolean isLegalMove(BoardView board, Move move) {
        // TODO: check both coordinates and the target cell
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public GameResult result(BoardView board) {
        // TODO: check wins first, then draw, then ongoing
        throw new UnsupportedOperationException("TODO");
    }
}
