package arena.players;

import arena.engine.BoardView;
import arena.engine.CellState;
import arena.engine.Move;
import arena.engine.Player;

/**
 * STUDENT TASK — a small heuristic player.
 * Recommended order: take an immediate win, block an immediate loss, then
 * prefer the center and corners. Simulate on a copy of the board.
 */
public class TicTacToeHeuristicPlayer implements Player {
    private final String name;
    private final CellState disc;

    public TicTacToeHeuristicPlayer(String name, CellState disc) {
        this.name = name;
        this.disc = disc;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public Move chooseMove(BoardView board) {
        // TODO: use TicTacToeBoard.copy() to try possible moves
        throw new UnsupportedOperationException("TODO");
    }
}
