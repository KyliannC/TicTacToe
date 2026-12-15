package arena.players;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import arena.engine.CellState;
import arena.engine.Move;
import arena.engine.TicTacToeBoard;

/** Specification for the solo heuristic player. */
public class TicTacToeHeuristicPlayerTest {

    @Test
    public void testTakesWinningCell() {
        TicTacToeBoard board = new TicTacToeBoard();
        board.play(Move.at(0, 0), CellState.P1);
        board.play(Move.at(0, 1), CellState.P1);
        Move move = new TicTacToeHeuristicPlayer("H", CellState.P1).chooseMove(board);
        assertEquals(0, move.getRow());
        assertEquals(2, move.getColumn());
    }

    @Test
    public void testBlocksOpponent() {
        TicTacToeBoard board = new TicTacToeBoard();
        board.play(Move.at(1, 0), CellState.P2);
        board.play(Move.at(1, 1), CellState.P2);
        Move move = new TicTacToeHeuristicPlayer("H", CellState.P1).chooseMove(board);
        assertEquals(1, move.getRow());
        assertEquals(2, move.getColumn());
    }

    @Test
    public void testPrefersCenter() {
        Move move = new TicTacToeHeuristicPlayer("H", CellState.P1)
                .chooseMove(new TicTacToeBoard());
        assertEquals(1, move.getRow());
        assertEquals(1, move.getColumn());
    }
}
