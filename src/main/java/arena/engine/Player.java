package arena.engine;

/**
 * A player: human (console) or artificial (strategy).
 * Given only a read-only board, it chooses its next move.
 */
public interface Player {
    String name();
    Move chooseMove(BoardView board);
}
