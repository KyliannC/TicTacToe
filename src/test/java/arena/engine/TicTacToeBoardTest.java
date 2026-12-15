package arena.engine;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Baseline tests for the supplied Tic-Tac-Toe board. */
public class TicTacToeBoardTest {

    @Test
    public void testPlayAndReadCell() {
        TicTacToeBoard board = new TicTacToeBoard();
        board.play(Move.at(1, 2), CellState.P1);
        assertEquals(CellState.P1, board.cellAt(1, 2));
        assertEquals(CellState.EMPTY, board.cellAt(0, 0));
    }

    @Test
    public void testOccupiedCellRejected() {
        TicTacToeBoard board = new TicTacToeBoard();
        board.play(Move.at(0, 0), CellState.P1);
        try {
            board.play(Move.at(0, 0), CellState.P2);
            org.junit.Assert.fail("expected IllegalStateException");
        } catch (IllegalStateException e) {
            // expected
        }
    }

    @Test
    public void testFullBoard() {
        TicTacToeBoard board = new TicTacToeBoard();
        assertFalse(board.isFull());
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board.play(Move.at(r, c), CellState.P1);
            }
        }
        assertTrue(board.isFull());
    }

    @Test
    public void testCopyDoesNotChangeOriginal() {
        TicTacToeBoard board = new TicTacToeBoard();
        board.play(Move.at(0, 0), CellState.P1);
        TicTacToeBoard copy = board.copy();
        copy.play(Move.at(2, 2), CellState.P2);
        assertEquals(CellState.EMPTY, board.cellAt(2, 2));
        assertEquals(CellState.P2, copy.cellAt(2, 2));
    }
}
