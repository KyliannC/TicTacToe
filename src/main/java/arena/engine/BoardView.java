package arena.engine;

/**
 * Read-only view of a board, as seen by players (AIs).
 * Players never mutate the board directly — the game applies their moves.
 */
public interface BoardView {
    int rows();
    int cols();
    CellState cellAt(int row, int column);
}
