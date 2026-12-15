package arena.demo;

import arena.engine.GameResult;
import arena.engine.TicTacToeGame;
import arena.players.FirstValidGridPlayer;
import arena.players.RandomGridPlayer;

/** Automatic Tic-Tac-Toe game. No keyboard input is needed. */
public class TicTacToeDemoMain {

    public static void main(String[] args) {
        TicTacToeGame game = new TicTacToeGame();
        game.setMoveListener((player, move, board) -> {
            System.out.println("\n" + player.name() + " plays " + move);
            ConsoleView.print(board);
        });

        GameResult result = game.play(
                new RandomGridPlayer("RND", 7),
                new FirstValidGridPlayer("FIRST"));
        System.out.println("\nResult: " + result);
    }
}
