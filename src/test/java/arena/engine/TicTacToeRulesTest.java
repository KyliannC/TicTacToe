package arena.engine;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Specification for the solo Tic-Tac-Toe rules. */
public class TicTacToeRulesTest {

    private final TicTacToeRules rules = new TicTacToeRules();

    @Test
    public void testEmptyBoardIsOngoing() {
        assertEquals(GameResult.ONGOING, rules.result(new TicTacToeBoard()));
    }

    @Test
    public void testLegalAndIllegalMoves() {
        TicTacToeBoard board = new TicTacToeBoard();
        assertTrue(rules.isLegalMove(board, Move.at(0, 0)));
        assertFalse(rules.isLegalMove(board, Move.at(3, 0)));
        assertFalse(rules.isLegalMove(board, Move.at(0, -1)));
        board.play(Move.at(0, 0), CellState.P1);
        assertFalse(rules.isLegalMove(board, Move.at(0, 0)));
    }

    @Test
    public void testRowWin() {
        TicTacToeBoard board = new TicTacToeBoard();
        for (int c = 0; c < 3; c++) {
            board.play(Move.at(1, c), CellState.P1);
        }
        assertEquals(GameResult.P1_WINS, rules.result(board));
    }

    @Test
    public void testColumnWin() {
        TicTacToeBoard board = new TicTacToeBoard();
        for (int r = 0; r < 3; r++) {
            board.play(Move.at(r, 2), CellState.P2);
        }
        assertEquals(GameResult.P2_WINS, rules.result(board));
    }

    @Test
    public void testDiagonalWins() {
        TicTacToeBoard board = new TicTacToeBoard();
        for (int i = 0; i < 3; i++) {
            board.play(Move.at(i, i), CellState.P1);
        }
        assertEquals(GameResult.P1_WINS, rules.result(board));

        TicTacToeBoard other = new TicTacToeBoard();
        for (int i = 0; i < 3; i++) {
            other.play(Move.at(i, 2 - i), CellState.P2);
        }
        assertEquals(GameResult.P2_WINS, rules.result(other));
    }

    @Test
    public void testDraw() {
        TicTacToeBoard board = new TicTacToeBoard();
        CellState[][] layout = {
            { CellState.P1, CellState.P2, CellState.P1 },
            { CellState.P1, CellState.P2, CellState.P2 },
            { CellState.P2, CellState.P1, CellState.P1 },
        };
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board.play(Move.at(r, c), layout[r][c]);
            }
        }
        assertEquals(GameResult.DRAW, rules.result(board));
    }
}
