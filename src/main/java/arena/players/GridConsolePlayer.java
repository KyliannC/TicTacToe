package arena.players;

import java.util.Scanner;

import arena.engine.BoardView;
import arena.engine.Move;
import arena.engine.Player;

/** Reads Tic-Tac-Toe moves as two integers: row then column (0, 1, or 2). */
public class GridConsolePlayer implements Player {
    private final String name;
    private final Scanner scanner;

    public GridConsolePlayer(String name, Scanner scanner) {
        this.name = name;
        this.scanner = scanner;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public Move chooseMove(BoardView board) {
        while (true) {
            System.out.print(name + ", row and column (for example 0 2)? ");
            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\s+");
            try {
                if (parts.length == 2) {
                    int row = Integer.parseInt(parts[0]);
                    int column = Integer.parseInt(parts[1]);
                    if (row >= 0 && row < board.rows()
                            && column >= 0 && column < board.cols()) {
                        return Move.at(row, column);
                    }
                }
            } catch (NumberFormatException e) {
                // ask again
            }
            System.out.println("Use two numbers between 0 and " + (board.rows() - 1)
                    + ", separated by a space.");
        }
    }
}
