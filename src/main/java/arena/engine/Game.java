package arena.engine;

/**
 * The game loop, as a Template Method (cf. Lab 6): the skeleton is fixed and
 * final, concrete games only fill the steps. An illegal move forfeits the
 * game for the offending player (deterministic, testable behavior).
 */
public abstract class Game {

    private GameListener listener = (p1, p2, result, moves) -> {
    };
    private MoveListener moveListener = (player, move, board) -> {
    };

    public void setListener(GameListener listener) {
        this.listener = listener;
    }

    public void setMoveListener(MoveListener moveListener) {
        this.moveListener = moveListener;
    }

    /** Plays a full game of p1 (first) vs p2 and returns its outcome. */
    public final GameResult play(Player p1, Player p2) {
        init();
        Player current = p1;
        Player other = p2;
        int moves = 0;
        while (true) {
            Move move = current.chooseMove(view());
            if (!rules().isLegalMove(view(), move)) {
                GameResult forfeit = current == p1 ? GameResult.P2_WINS : GameResult.P1_WINS;
                finish(forfeit);
                listener.onGameEnd(p1, p2, forfeit, moves);
                return forfeit;
            }
            applyMove(move, current == p1 ? CellState.P1 : CellState.P2);
            moveListener.onMove(current, move, view());
            moves++;
            GameResult result = rules().result(view());
            if (result != GameResult.ONGOING) {
                finish(result);
                listener.onGameEnd(p1, p2, result, moves);
                return result;
            }
            Player tmp = current;
            current = other;
            other = tmp;
        }
    }

    /** Optional setup before the first move. */
    protected void init() {
    }

    /** Optional teardown after the last move. */
    protected void finish(GameResult result) {
    }

    protected abstract BoardView view();

    protected abstract Rules rules();

    protected abstract void applyMove(Move move, CellState disc);
}
