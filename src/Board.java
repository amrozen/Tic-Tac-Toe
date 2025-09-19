// 207811324 Amit Rozenfeld


/**
 * This class represents the board of the game.
 * It contains the board size and the board itself, and methods to ensure the game is played correctly.
 */
public class Board {
    private int boardSize;
    private char[][] board;

    private Board() {
    }

    /**
     * Constructor for the Board class.
     * @param boardSize the size of the board
     */
    public Board(int boardSize) {
        this.boardSize = boardSize;
        this.setBoard();
    }

    /**
     * Method to set the board size.
     * @param boardSize the size of the board
     */
    public void setBoardSize(int boardSize) {
        this.boardSize = boardSize;
    }

    /**
     * Method to get the board size.
     * @return the size of the board
     */
    public int getBoardSize() {
        return this.boardSize;
    }

    /**
     * Method to get a marker on a specific cell in the board.
     * @param i the row
     * @param j the column
     * @return the marker in the cell
     */
    public char getCell(int i, int j) {
        return this.board[i][j];
    }

    private void setBoard() {
        this.board = new char[this.boardSize][this.boardSize];

        for (int i = 0; i < this.boardSize; ++i) {
            for (int j = 0; j < board[0].length; ++j) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Method to print the board.
     */
    public void print() {
        StringBuilder topBottomBoundary = new StringBuilder();

        topBottomBoundary.append("+---".repeat(Math.max(0, this.boardSize)));
        topBottomBoundary.append("+");

        for (char[] row : this.board) {
            System.out.println(topBottomBoundary);

            for (char cell : row) {
                System.out.print("| " + cell + " ");
            }
            System.out.println("|");
        }
        System.out.println(topBottomBoundary);
        System.out.println();
    }

    /**
     * Method to place a move on the board.
     * @param checkMark the check mark to place
     * @param movePosition the position to place the check mark in
     */
    public void placeTheMove(char checkMark, int movePosition) {
        int i = (movePosition - 1) / this.board.length;
        int j = (movePosition - 1) % this.board.length;
        this.board[i][j] = checkMark;
    }

    /**
     * Method for checking if a player has won the game.
     *
     * @param player The player to check if they have won the game.
     * @return True if the player has won the game, false otherwise
     */
    public boolean checkWin(char player) {
        return this.checkRows(player) || this.checkColumns(player)
                || this.checkDiagonals(player);
    }

    /**
     * Method for checking if a player has won the game by filling a row.
     *
     * @param player the player which we are checking if they have won the game
     * @return True if the player has won the game, false otherwise
     */
    public boolean checkRows(char player) {
        for (int i = 0; i < this.boardSize; i++) {
            int consecutive = 0;
            for (int j = 0; j < this.boardSize; j++) {
                if (this.board[i][j] == player) {
                    consecutive++;
                }
                if (consecutive == this.boardSize) {
                    return true;
                }
            }
        }
        return false;
    }


    /**
     * Method for checking if a player has won the game by filling a column.
     *
     * @param player the player which we are checking if they have won the game
     * @return True if the player has won the game, false otherwise
     */
    public boolean checkColumns(char player) {
        for (int i = 0; i < this.boardSize; i++) {
            int consecutive = 0;
            for (int j = 0; j < this.boardSize; j++) {
                if (this.board[j][i] == player) {
                    consecutive++;
                }
                if (consecutive == this.boardSize) {
                    return true;
                }
            }
        }
        return false;
    }


    /**
     * Method for checking if a player has won the game by filling a diagonal.
     *
     * @param player the player which we are checking if they have won the game
     * @return True if the player has won the game, false otherwise
     */
    public boolean checkDiagonals(char player) {
        int consecutive = 0;
        for (int i = 0; i < this.boardSize; i++) {
            if (this.board[i][i] == player) {
                consecutive++;
            }
            if (consecutive == this.boardSize) {
                return true;
            }
        }
        consecutive = 0;
        for (int i = 0; i < this.boardSize; i++) {
            if (this.board[i][this.boardSize - 1 - i] == player) {
                consecutive++;
            }
            if (consecutive == this.boardSize) {
                return true;
            }
        }
        return false;
    }

    /**
     * Method for checking if a position is valid.
     *
     * @param position the position being checked
     * @return true if the position is valid, false otherwise
     */
    public boolean isValidPosition(String position) {
        // added trim so if there are spaces in the input it will still be valid
        try {
            int movePosition = Integer.parseInt(position.trim());
            if (movePosition < 1 || movePosition > this.boardSize * this.boardSize) {
                return false;
            }
            int i = (movePosition - 1) / this.board.length;
            int j = (movePosition - 1) % this.board.length;
            return this.board[i][j] == ' ';
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Method for checking if the board is full.
     *
     * @return True if the board is full, false otherwise
     */
    public boolean isFull() {
        for (int i = 0; i < this.boardSize; i++) {
            for (int j = 0; j < this.boardSize; j++) {
                if (this.board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
