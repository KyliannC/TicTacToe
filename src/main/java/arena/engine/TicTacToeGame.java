package arena.engine;

/**
 * Tic-Tac-Toe on the same Game loop as Connect-Four.
 * Students implement the rules; the board and move application are supplied.
 */
public class TicTacToeGame extends Game {
    private final TicTacToeBoard board;
    private final TicTacToeRules rules = new TicTacToeRules();

    public TicTacToeGame() {
        this.board = new TicTacToeBoard();
    }

    @Override
    protected BoardView view() {
        return board;
    }

    @Override
    protected Rules rules() {
        return rules;
    }

    @Override
    protected void applyMove(Move move, CellState disc) {
        board.play(move, disc);
    }

    public TicTacToeBoard getBoard() {
        return board;
    }
}
