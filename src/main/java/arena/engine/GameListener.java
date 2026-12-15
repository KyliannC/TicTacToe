package arena.engine;

/**
 * Observer of finished games (match recording, statistics, ...).
 * Wiring a listener never touches the game loop (Open/Closed Principle).
 */
public interface GameListener {
    void onGameEnd(Player p1, Player p2, GameResult result, int moveCount);
}
