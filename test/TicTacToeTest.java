// 207811324 Amit Rozenfeld

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;


/**
 * This class tests methods in the TicTacToe and Board classes.
 */
public class TicTacToeTest {

    /**
     * This test validates the checkWin method in the Board class.
     */
    @Test
    public void checkWinTest() {
        // check for horizontal win
        Board board1 = new Board(3);
        board1.placeTheMove('X', 1);
        board1.placeTheMove('X', 2);
        board1.placeTheMove('X', 3);
        assertTrue(board1.checkWin('X'));

        // check for vertical win
        Board board2 = new Board(6);
        board2.placeTheMove('O', 1);
        board2.placeTheMove('O', 7);
        board2.placeTheMove('O', 13);
        board2.placeTheMove('O', 19);
        board2.placeTheMove('O', 25);
        board2.placeTheMove('O', 31);
        assertTrue(board2.checkWin('O'));

        // check for both diagonals win
        Board board3 = new Board(4);
        board3.placeTheMove('X', 1);
        board3.placeTheMove('X', 6);
        board3.placeTheMove('X', 11);
        board3.placeTheMove('X', 16);
        assertTrue(board3.checkWin('X'));
        board3.placeTheMove('O', 4);
        board3.placeTheMove('O', 7);
        board3.placeTheMove('O', 10);
        board3.placeTheMove('O', 13);
        assertTrue(board3.checkWin('O'));

        // check for no win
        Board board4 = new Board(3);
        // empty board
        assertFalse(board4.checkWin('X'));
        assertFalse(board4.checkWin('O'));
        board4.placeTheMove('X', 1);
        board4.placeTheMove('O', 2);
        board4.placeTheMove('X', 3);
        // partially filled board
        assertFalse(board4.checkWin('X'));
        assertFalse(board4.checkWin('O'));
        board4.placeTheMove('O', 4);
        board4.placeTheMove('X', 5);
        board4.placeTheMove('O', 6);
        board4.placeTheMove('O', 7);
        board4.placeTheMove('X', 8);
        board4.placeTheMove('O', 9);
        // full board with no win
        assertFalse(board4.checkWin('X'));
        assertFalse(board4.checkWin('O'));



    }

    /**
     * This test validates handleWinner method in the TicTacToe class.
     */
    @Test
    public void handleWinnerTest() {
        Player player1 = new Player("PLAYER-X", 1, 'X');
        Player player2 = new Player("PLAYER-O", 2, 'O');
        TicTacToe game = new TicTacToe(player1, player2);
        game.setBoard(new Board(3));

        // validating that player is initialized with 0 wins
        Assert.assertEquals(0, player1.getNumberOfWins());

        // handleWinner should increment the winner's number of wins
        game.handleWinner(player1);
        Assert.assertEquals(1, player1.getNumberOfWins());

        // handleWinner on second player
        game.handleWinner(player2);
        Assert.assertEquals(1, player2.getNumberOfWins());

        // handleWinner on second player again
        game.handleWinner(player2);
        Assert.assertEquals(2, player2.getNumberOfWins());
    }


    /**
     * This test validates the isValidPosition method in the Board class.
     */
    @Test
    public void isValidPositionTest() {
        // checking valid positions
        Board board = new Board(5);
        assertTrue(board.isValidPosition("7"));
        assertTrue(board.isValidPosition("25"));
        assertTrue(board.isValidPosition(" 1")); // valid position - proceeded with whitespace

        // checking invalid positions
        assertFalse(board.isValidPosition("26")); // out of bounds
        assertFalse(board.isValidPosition("0")); // out of bounds
        assertFalse(board.isValidPosition("-1")); // negative number
        assertFalse(board.isValidPosition("a")); // non-numerical value
        assertFalse(board.isValidPosition("5.5")); // non-integer value
        assertFalse(board.isValidPosition("")); // empty string
        assertFalse(board.isValidPosition(" ")); // whitespace

        // placing moves on the board and checking if the positions are valid
        board.placeTheMove('X', 7);
        board.placeTheMove('O', 25);
        board.placeTheMove('X', 1);
        assertFalse(board.isValidPosition("7")); // an invalid position - already taken
        assertFalse(board.isValidPosition("25")); // an invalid position - already taken
        assertTrue(board.isValidPosition("10")); // a valid position - not taken

    }


    /**
     * This test validates the isFull method in the Board class.
     */
    @Test
    public void isFullTest() {
        Board board = new Board(10);
        // empty board
        assertFalse(board.isFull());
        // filling all the positions on the board except the first and last one
        for (int i = 2; i < board.getBoardSize() * board.getBoardSize(); i++) {
            board.placeTheMove('X', i);
        }
        assertFalse(board.isFull());
        // filling the last position on the board
        board.placeTheMove('O', board.getBoardSize() * board.getBoardSize());
        assertFalse(board.isFull());
        // filling the first position on the board
        board.placeTheMove('O', 1);
        assertTrue(board.isFull());
    }


    /**
     * This test validates the verifyBoardSize method in the TicTacToe class.
     */
    @Test
    public void verifyBoardSizeTest() {
        TicTacToe game = new TicTacToe();

        // checking invalid board sizes
        assertFalse(game.verifyBoardSize("")); // empty string
        assertFalse(game.verifyBoardSize(" ")); // whitespace
        assertFalse(game.verifyBoardSize("2")); // less than 3
        assertFalse(game.verifyBoardSize("11")); // more than 10
        assertFalse(game.verifyBoardSize("-3")); // negative number
        assertFalse(game.verifyBoardSize("5.5")); // non-integer value
        assertFalse(game.verifyBoardSize("bb")); // non-numerical value

        // checking valid board sizes
        assertTrue(game.verifyBoardSize("10")); // valid size
        assertTrue(game.verifyBoardSize("7")); // valid size
        assertTrue(game.verifyBoardSize(" 3")); // valid size - proceeded with whitespace

    }
}

