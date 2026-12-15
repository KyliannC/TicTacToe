package arena.engine;

/**
 * The rules of one specific game: which moves are legal, and whether the
 * position is finished (and how). Implemented by students per game.
 */
public interface Rules {
    boolean isLegalMove(BoardView board, Move move);
    GameResult result(BoardView board);
}
