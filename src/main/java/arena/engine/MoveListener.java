package arena.engine;

/**
 * Optional notification after each accepted move. The game loop stays the
 * same; the console demo uses this to display the board as the game goes on.
 */
public interface MoveListener {
    void onMove(Player player, Move move, BoardView board);
}
