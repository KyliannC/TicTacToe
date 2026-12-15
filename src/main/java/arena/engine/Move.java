package arena.engine;

/**
 * A move. Connect-Four only uses {@code column} (discs fall down);
 * Tic-Tac-Toe uses {@code row} + {@code column}. Use the factories.
 */
public class Move {
    private final int column;
    private final int row;

    private Move(int column, int row) {
        this.column = column;
        this.row = row;
    }

    /** Connect-Four style move: drop a disc in a column. */
    public static Move drop(int column) {
        return new Move(column, -1);
    }

    /** Tic-Tac-Toe style move: play a cell. */
    public static Move at(int row, int column) {
        return new Move(column, row);
    }

    public int getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    @Override
    public String toString() {
        return row < 0 ? "drop(" + column + ")" : "at(" + row + "," + column + ")";
    }
}
