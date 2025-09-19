// 207811324 Amit Rozenfeld

import java.util.Scanner;

/**
 * This class represents a TicTacToe game.
 * contains two players and a board
 */
public final class TicTacToe {
    private static Scanner sc;
    private Player player1 = new Player("PLAYER-X", 1, 'X');
    private Player player2 = new Player("PLAYER-O", 2, 'O');
    private Board board;


    /**
     * Constructor for the TicTacToe class.
     */
    public TicTacToe() {
        sc = new Scanner(System.in);
    }

    /**
     * Constructor for the TicTacToe class, for playing with custom players.
     * @param player1 the first player
     * @param player2 the second player
     */
    public TicTacToe(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        sc = new Scanner(System.in);
    }

    /**
     * This method runs the game.
     * It allows each player to make a move and checks if the game is over.
     */
    public void play() {
        Player currentPlayer = this.player1;
        if (!this.playAgain()) {
            this.gameOver();
            return;
        }

        while (true) {
            currentPlayer.move(this.board);
            if (this.board.checkWin(currentPlayer.getMarker())) {
                this.handleWinner(currentPlayer);
                if (!this.playAgain()) {
                    this.gameOver();
                    return;
                }
            } else if (this.board.isFull()) {
                System.out.println("The board is full. It's a tie!");
                if (!this.playAgain()) {
                    this.gameOver();
                    return;
                } else {
                    continue;
                }
            }

            currentPlayer = currentPlayer == this.player1 ? this.player2 : this.player1;
        }
    }

    private void gameOver() {
        this.printResults();
        sc.close();
        this.player1.closeSC();
        this.player2.closeSC();
    }

    /**
     * Method for handling the winner of the game.
     * @param winner the player who has won the game.
     */
    public void handleWinner(Player winner) {
        System.out.println(winner.getName() + " has won this round!");
        winner.incrementNumberOfWins();
        // reset the board
        this.setBoard(new Board(this.board.getBoardSize()));
    }

    private void welcome() {
        System.out.println("Hit \"y/Y\" to start a new game. Or hit any other key to exit.");
    }

    private int getBoardSize() {
        while (true) {
            System.out.print("Please enter your preferred SIZE of the board");
            System.out.println(" (from 3 to 10. 3 -> 3x3; 4 -> 4x4; 10 -> 10x10, etc): ");

            if (sc.hasNextLine()) {
                String userInput = sc.nextLine();
                if (this.verifyBoardSize(userInput)) {
                    return Integer.parseInt(userInput.trim());
                }
            }
        }
    }


    /**
     * Method for verifying if the board size is valid.
     * @param boardSize the board size to verify.
     * @return true if the board size is valid, false otherwise.
     */
    public boolean verifyBoardSize(String boardSize) {
        // added trim so if there are spaces in the input it will still be valid
        try {
            int size = Integer.parseInt(boardSize.trim());
            if (size < 3 || size > 10) {
                System.out.println("Invalid board size. Please enter a value from 3 to 10.");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            System.out.println("Invalid board size. Please enter a value from 3 to 10.");
            return false;
        }
    }

    /**
     * Method for checking if the players want to play again and handling their decision.
     * @return true if the players want to play again, false otherwise.
     */
    private boolean playAgain() {
        this.welcome();
        sc = new Scanner((System.in));
        String userDecision = sc.nextLine();

        if (userDecision.equalsIgnoreCase("Y")) {
            int boardSize = this.getBoardSize();
            this.board = new Board(boardSize);
            return true;
        }

        return false;
    }

    /**
     * Method for printing the results of the game when the game is over.
     */
    public void printResults() {
        System.out.println("Player " + this.player1.getName()
                + " has won: " + this.player1.getNumberOfWins() + " time(s).");
        System.out.println("Player " + this.player2.getName()
                + " has won: " + this.player2.getNumberOfWins() + " time(s).");

        if (this.player1.getNumberOfWins() == this.player2.getNumberOfWins()) {
            System.out.println("Its a tie!");
        } else {
            String winner = this.player1.getNumberOfWins() > this.player2.getNumberOfWins()
                    ? this.player1.getName() : this.player2.getName();
            System.out.println("The final winner is: " + winner + "!!!");
        }

        System.out.println();
    }

    /**
     * Method for setting the board of the game.
     * @param board the board to set.
     */
    public void setBoard(Board board) {
        this.board = board;
    }
}
