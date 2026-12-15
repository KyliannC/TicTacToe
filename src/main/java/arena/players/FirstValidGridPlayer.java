package arena.players;

import arena.engine.BoardView;
import arena.engine.CellState;
import arena.engine.Move;
import arena.engine.Player;

/** Plays the first empty cell, row by row. A deliberately weak baseline. */
public class FirstValidGridPlayer implements Player {
    private final String name;

    public FirstValidGridPlayer(String name) {
        this.name = name;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public Move chooseMove(BoardView board) {
        for (int r = 0; r < board.rows(); r++) {
            for (int c = 0; c < board.cols(); c++) {
                if (board.cellAt(r, c) == CellState.EMPTY) {
                    return Move.at(r, c);
                }
            }
        }
        return Move.at(0, 0);
    }
}
