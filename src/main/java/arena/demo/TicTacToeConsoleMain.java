package arena.demo;

import java.util.Scanner;

import arena.engine.GameResult;
import arena.engine.TicTacToeGame;
import arena.players.GridConsolePlayer;
import arena.players.RandomGridPlayer;

/** Human (X) against a seeded random computer (O) on a 3x3 board. */
public class TicTacToeConsoleMain {

    public static void main(String[] args) {
        TicTacToeGame game = new TicTacToeGame();
        Scanner scanner = new Scanner(System.in);
        GridConsolePlayer human = new GridConsolePlayer("You", scanner);

        System.out.println("Tic-Tac-Toe — you are X, the computer is O.");
        System.out.println("Enter row and column, from 0 to 2, separated by a space.");
        ConsoleView.print(game.getBoard());
        game.setMoveListener((player, move, board) -> {
            System.out.println("\n" + player.name() + " plays " + move);
            ConsoleView.print(board);
        });

        GameResult result = game.play(human, new RandomGridPlayer("Computer", 42));
        System.out.println("Result: " + result);
    }
}
