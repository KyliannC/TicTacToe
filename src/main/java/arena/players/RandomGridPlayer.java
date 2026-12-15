package arena.players;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import arena.engine.BoardView;
import arena.engine.CellState;
import arena.engine.Move;
import arena.engine.Player;

/** Chooses a random empty cell. Used by the Tic-Tac-Toe demos and tests. */
public class RandomGridPlayer implements Player {
    private final String name;
    private final Random random;

    public RandomGridPlayer(String name, long seed) {
        this.name = name;
        this.random = new Random(seed);
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public Move chooseMove(BoardView board) {
        List<Move> free = new ArrayList<>();
        for (int r = 0; r < board.rows(); r++) {
            for (int c = 0; c < board.cols(); c++) {
                if (board.cellAt(r, c) == CellState.EMPTY) {
                    free.add(Move.at(r, c));
                }
            }
        }
        return free.get(random.nextInt(free.size()));
    }
}
