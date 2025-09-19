// 207811324 Amit Rozenfeld

import java.util.Scanner;

/**
 * This class represents a player in the TicTacToe game.
 */
public class Player {
    private final int id;
    private final String name;
    private final char marker;
    private final Scanner sc;
    private int numberOfWins;

    /**
     * Constructor for a Player.
     *
     * @param name   the name of the player
     * @param id     the id of the player
     * @param marker the marker that the player will use
     */
    public Player(String name, int id, char marker) {
        this.id = id;
        this.name = name;
        this.numberOfWins = 0;
        this.marker = marker;
        sc = new Scanner(System.in);
    }

    /**
     * Method to get the id of the player.
     *
     * @return the id of the player
     */
    public int getId() {
        return id;
    }

    /**
     * Method to get the name of the player.
     *
     * @return the name of the player
     */
    public String getName() {
        return this.name;
    }

    /**
     * Method to get the marker of the player.
     *
     * @return the marker of the player
     */
    public char getMarker() {
        return this.marker;
    }

    /**
     * Method to get the scanner of the player.
     *
     * @return the scanner of the player
     */
    public Scanner getSC() {
        return this.sc;
    }

    /**
     * Method to close the scanner of the player.
     */
    public void closeSC() {
        this.sc.close();
    }

    /**
     * Method to get the number of wins of the player.
     *
     * @return the number of wins of the player
     */
    public int getNumberOfWins() {
        return this.numberOfWins;
    }

    /**
     * Method to increase the players number of wins by 1.
     */
    public void incrementNumberOfWins() {
        this.numberOfWins++;
    }

    /**
     * Method to reset the number of wins of the player to 0.
     */
    public void resetNumberOfWins() {
        this.numberOfWins = 0;
    }

    /**
     * This method allows the player to make a move on the board.
     * it receives the players wanted move, validates it and places it on the board.
     *
     * @param board the board to make the move on
     */
    public void move(Board board) {
        String movePos;

        while (true) {
            System.out.println("Player " + this.name + ", please enter your move. (enter a value from 1 - "
                    + board.getBoardSize() * board.getBoardSize() + ")");
            board.print();

            if (sc.hasNextLine()) {
                movePos = sc.nextLine();

                if (!board.isValidPosition(movePos)) {
                    System.out.println("Invalid move. Please try again.");
                } else {
                    break;
                }
            }
        }
        board.placeTheMove(this.marker, Integer.parseInt(movePos.trim()));
    }
}
