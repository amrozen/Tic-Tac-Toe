// 207811324 Amit Rozenfeld

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class AutoPlayerTest {

    /**
     * This test validates the move method in the AutoPlayer class.
     * each assertion will check that the player has made the wanted number of moves.
     */
    @Test
    public void moveTest() {
        AutoPlayer player1 = new AutoPlayer("Player 1", 1, 'X');
        AutoPlayer player2 = new AutoPlayer("Player 2", 2, 'O');
        Board board = new Board(3);

        // placing 1 move for player 1
        player1.move(board);
        int p1NumOfMoves = numOfUsedCells(board, player1.getMarker());
        // player 1 should have made 1 move, the board should not be full and player 1 should not have won
        assertEquals(1, p1NumOfMoves);
        assertEquals(8, numOfFreeCells(board));
        assertFalse(board.isFull());
        assertFalse(board.checkWin(player1.getMarker()));

        // placing 3 moves for player 2
        player2.move(board);
        player2.move(board);
        player2.move(board);
        int p2NumOfMoves = numOfUsedCells(board, player2.getMarker());

        // player 2 should have made 3 moves and the board should not be full
        assertEquals(3, p2NumOfMoves);
        assertEquals(5, numOfFreeCells(board));
        assertFalse(board.isFull());


        // filling the rest of the board with 'X' markers
        int remainingMoves = numOfFreeCells(board);
        for (int i = 0; i < remainingMoves; i++) {
            player1.move(board);
        }
        int P1NumOfMoves = numOfUsedCells(board, player1.getMarker());
        /*
         in total player 1 should have made 6 moves and the board should be full. also if the
         markers were positioned properly there has to be a winner
         */
        assertEquals(6, P1NumOfMoves);
        assertTrue(board.isFull());
        assertTrue(board.checkWin(player1.getMarker()) || board.checkWin(player2.getMarker()));

    }

    /**
     * Helper method to count the number of free cells in the board.
     * @param board the board to count the free cells in
     * @return the number of free cells in the board
     */
    private int numOfFreeCells(Board board) {
        int boardSize = board.getBoardSize();
        int freeCells = 0;
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (board.getCell(i, j) == ' ') {
                    freeCells++;
                }
            }
        }
        return freeCells;
    }

    /**
     * Helper method to count the number of cells occupied by a specific marker in the board.
     * @param board the board to count the cells in
     * @param marker the marker to check for
     * @return the number of cells occupied by the marker
     */
    private int numOfUsedCells(Board board, char marker) {
        int boardSize = board.getBoardSize();
        int usedCells = 0;
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (board.getCell(i, j) == marker) {
                    usedCells++;
                }
            }
        }
        return usedCells;
    }
}
