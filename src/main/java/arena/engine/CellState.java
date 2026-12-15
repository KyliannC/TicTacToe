package arena.engine;

/**
 * What occupies a cell, from the engine's point of view.
 * P1 / P2 are "first player" / "second player" — neutral names so the same
 * engine serves Connect-Four (Red/Yellow) and Tic-Tac-Toe (X/O).
 */
public enum CellState {
    EMPTY,
    P1,
    P2
}
