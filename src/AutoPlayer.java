// 207811324 Amit Rozenfeld

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * This class represents an automatic player in the TicTacToe game.
 * an automatic player randomly places a move on the board without using user input.
 */
public class AutoPlayer extends Player {
    private final Random random = new Random();

    /**
     * Constructor for an AutoPlayer.
     *
     * @param name the auto-player's name
     * @param id the auto-player's id
     * @param marker the auto-player's marker
     */
    public AutoPlayer(String name, int id, char marker) {
        super(name, id, marker);
    }

    /**
     * Method to make a move on the board.
     * chooses a random position from a list of free positions so that the user will not have to wait
     *
     * @param board the board to make the move on
     */
    @Override
    public void move(Board board) {
        // print the same prompt a regular player would see
        System.out.println("Player " + this.getName() + ", please enter your move. (enter a value from 1 - "
                + board.getBoardSize() * board.getBoardSize() + ")");
        board.print();

        // creating a list of all free positions
        List<Integer> validPositions = new ArrayList<>();
        int maxPosition = board.getBoardSize() * board.getBoardSize();
        for (int i = 1; i <= maxPosition; i++) {
            String position = Integer.toString(i);
            if (board.isValidPosition(position)) {
                validPositions.add(i);
            }
        }
        // randomly choosing and placing a position from the list of free positions
        int randomPosition = validPositions.get(random.nextInt(validPositions.size()));

        board.placeTheMove(this.getMarker(), randomPosition);
    }
}
