package Projekt2;

import java.util.Arrays;

/**
 * The class Board is representing the game board and contains basic
 * funtionality for playing tic-tac-toe.
 * The class creates an empty board.
 * The class supports functionality for checking if a square on the board is
 * available, placing a symbol in a square
 * and checking for a winning row.
 */
public class Board {
    /**
     * Creating a multidimensional array containing all squares for the board
     */
    private final Symbol[][] board;

    /**
     * Creates a board with the configured size and fills every square with EMPTY.
     */
    public Board() {
        /**
         * Setting the size of the board
         */
        this.board = new Symbol[Config.BOARD_SIZE][Config.BOARD_SIZE];

        /**
         * Filling every square on the board with the symbol for empty square
         */
        for (Symbol[] squares : board) {
            Arrays.fill(squares, Symbol.EMPTY);

        }
    }

    /**
     * Returns the board as a two dimensional array.
     * 
     * @return the board
     */
    public Symbol[][] getBoard() {
        return board;
    }

    /**
     * Returns the symbol at the given row and column.
     * Rows and columns start at 0.
     * 
     * @return the symbol in that square
     */
    public Symbol getSquare(int row, int column) {
        return board[row][column];
    }

    /** Places a symbol at the given row and column. */
    public void setSquare(int row, int column, Symbol symbol) {
        board[row][column] = symbol;
    }

    /** 
     * Prints the board to the terminal.
     */
    public void printBoard() {

        /** 
         * Loop through each row on the board
         */
        for (Symbol[] rows : board) {

            /**
             * Loop through each square in the row an print square symbol
             */
            for (Symbol square : rows) {
                System.out.print("[" + square.getSymbol() + "]");
            }

            /**
             * Print new line for next row
             */
            System.out.println();
        }

        /**
         * Print new line before next board
         */
        System.out.println();
    }

    /**
     * Checks if the given square is empty.
     * 
     * @return true if the square is empty; otherwise false
     */
    public boolean isSquareEmpty(int row, int column) {
        return getSquare(row, column) == Symbol.EMPTY;
    }

    /**
     * Checks if the given symbol has a winning vertical line.
     * 
     * @return true if there is a vertical win; otherwise false
     */
    /**
     * TODO: Consider refactoring later if needed
     *  - These methods contain similar logic
     *  - Could be made into one method accepting a direction parameter
    */
    public boolean winningVerticalRow(int row, int column, Symbol symbol) {
        
        /**
         * Integer used to check how many consecutive symbols the player has in a column
         */
        int consecutiveCounter = 0;

        /**
         * Variables used to set minimum and maximum coordinates
         * to check if there is a winning row,
         * adjusting for the edges of the board
         */
        int rowMinimumIndex = Math.max(0, row - Config.WIN_LENGTH);
        int rowMaximumIndex = Math.min(board.length, row + Config.WIN_LENGTH + 1);

        /**
         * Check for a winning row vertically
         */
        for (int i = rowMinimumIndex; i < rowMaximumIndex; i++) {

            if (board[i][column] == symbol) {
                consecutiveCounter++;

                if (consecutiveCounter >= Config.WIN_LENGTH) {
                    System.out.println("Vertical winner!");
                    return true;
                }
            }

            /**
             * If symbols are not consecutive reset counter
             */
            else {
                consecutiveCounter = 0;
            }
        }

        return false;
    }

    /**
     * Checks if the given symbol has a winning horizontal line.
     * 
     * @return true if there is a horizontal win; otherwise false
     */
    /**
     * TODO: Consider refactoring later if needed
     *  - These methods contain similar logic
     *  - Could be made into one method accepting a direction parameter
    */
    public boolean winningHorizontalRow(int row, int column, Symbol symbol) {
        
        /**
         * Integer used to check how many consecutive symbols the player has in a row
         */
        int consecutiveCounter = 0;

        /**
         * Variables used to set minimum and maximum coordinates
         * to check if there is a winning row,
         * adjusting for the edges of the board
         */
        int columnMinimumIndex = Math.max(0, column - Config.WIN_LENGTH);
        int columnMaximumIndex = Math.min(column + Config.WIN_LENGTH + 1, board.length);

        /** 
         * Check for a winning row horizontally
         */
        for (int i = columnMinimumIndex; i < columnMaximumIndex; i++) {
            if (board[row][i] == symbol) {
                consecutiveCounter++;

                if (consecutiveCounter >= Config.WIN_LENGTH) {
                    System.out.println("Horizontal win!");
                    return true;
                }
            }

            /**
             * If symbols are not consecutive reset counter
             */
            else {
                consecutiveCounter = 0;
            }
        }

        return false;
    }

    /**
     * Checks for a horizontal or vertical win at the given position.
     * 
     * @return true if there is a win; otherwise false
     */
    public boolean isWinner(int row, int column, Symbol symbol) {
        return winningHorizontalRow(row, column, symbol) || winningVerticalRow(row, column, symbol);

    }

    /**
     * Checks if a players move is valid. To be valid the square needs to be emtpy, the square needs to be on the board and 
     * needs to be adjecant to another symbol.
     * @param row the intended row index for the square the player wants to use
     * @param column the intended column index for the square the player wants to use
     * @returns true if the move is valid, otherwise false
     */
    public boolean isMoveValid(int row, int column)
    {
        //If the chosen square is not empty or is outside of the board it is not a valid move
        if (!isOnBoard(row, column) || !isSquareEmpty(row, column))
        {
            return false;
        }
        
        //Checks all three rows: one above, the current row and one below
        for (int rowOffset = -1; rowOffset <= 1; rowOffset++)
        {
            //Checks all three columns: one to the left, the current column and one to the right
            for (int columnOffset = -1; columnOffset <= 1; columnOffset++)
            {
                //We don't check the chosen square for a symbol, just the adjecents ones
                if (rowOffset == 0 && columnOffset == 0)
                {
                    continue;
                }

                int neighborRow = row + rowOffset;
                int neighborColumn = column + columnOffset;

                //If the square is on the board and if the square is not empty it is a valid square
                if (isOnBoard(neighborRow, neighborColumn)
                    && board[neighborRow][neighborColumn] != Symbol.EMPTY)
                {
                    return true;
                }
            }
        }    

        return false;
    }

    
    /**
     * Checks if a square is on the board 
     * @param row the row index for the square to check
     * @param column the row index for the square to check
     * @returns true if the square is on the board, false if it is outside the board
     */
    public boolean isOnBoard(int row, int column)
    {     
        //Checking if chosen square is outside the board in any direction
        return row >= 0 && row < board.length
            && column >= 0 && column < board[row].length;
    }


}