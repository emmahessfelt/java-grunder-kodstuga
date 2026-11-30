package Projekt2;

import java.util.Arrays;
/**
 * The class Board is representing the game board and contains basic funtionality for playing tic-tac-toe.
 * The class creates an empty board. 
 * The class supports functionality for checking if a square on the board is available, placing a symbol in a square
 * and checking for a winning row. 
 */

public class Board 
{
    //Multidimensional array containing all squares for the board
    private final Symbol[][] board;    

    public Board(int boardSize)
    {
        //Setting the size of the board
        this.board = new Symbol[boardSize][boardSize];       

        //Filling every square on the board with the symbol for empty square
        for (Symbol[] rows : board)
        {
            Arrays.fill(rows, Symbol.EMPTY);   
        }
    }    

    public Symbol[][] getBoard()
    {
        return board;
    }

    public Symbol getSquare(int x, int y)
    {      
        return board[x][y];
    }

    public void setSquare(int x, int y, Symbol symbol)
    {
        board[x][y] = symbol;        
    }

    public void printBoard()
    {
     
        //Loop through each row on the board
        for (Symbol[] rows : board)
        {
            //Loop through each square in the row an print square symbol
            for (Symbol square : rows)
            {
                System.out.print("[" + square.getSymbol() + "]");
            }

            //Print new line for next row
            System.out.println();
        }
        //Print new line before next board
        System.out.println();
    }

    public boolean isSquareEmpty(int x, int y)
    {    
        return getSquare(x, y) == Symbol.EMPTY;
    }

    public boolean winningVerticalRow(int x, int y, Symbol symbol)
    {
        //Integer used to check how many consecutive symbols the player has in a column
        int consecutiveCounter = 0;

        //Variables used to set minimum and maximum coordinates to check if there is a winning row
        //and adjusting for the edges of the board
        int columnCounterMinimum = Math.max(0, x - Config.WIN_LENGTH);
        int columnCounterMaximum = Math.min(board.length, x + Config.WIN_LENGTH + 1);       

        //Check for a winning row vertically
        for (int i = columnCounterMinimum; i < columnCounterMaximum; i++)
        {
            
            if (board[i][y] == symbol)
            {
                consecutiveCounter++;

                if (consecutiveCounter >= Config.WIN_LENGTH)
                {
                    System.out.println("Vertical winner!");
                    return true;
                } 
            }
            //If symbols are not consecutive reset counter
            else
            {
                consecutiveCounter = 0;
            }
        }

        return false;  
    }

    public boolean winningHorizontalRow(int x, int y, Symbol symbol)
    {
        //Integer used to check how many consecutive symbols the player has in a row
        int consecutiveCounter = 0;        

        //Variables used to set minimum and maximum coordinates to check if there is a winning row 
        //and adjusting for the edges of the board 
        int rowCounterMinimum = Math.max(0, y - Config.WIN_LENGTH);
        int rowCounterMaximum = Math.min(y + Config.WIN_LENGTH + 1, board.length);   
       
        //Check for a winning row horizontally        
        for (int i = rowCounterMinimum; i < rowCounterMaximum; i++)
        {            
            if (board[x][i] == symbol)
            {
                consecutiveCounter++;  
                
                if (consecutiveCounter >= Config.WIN_LENGTH)
                {
                    System.out.println("Horizontal win!");
                    return true;
                }
            }
            //If symbols are not consecutive reset counter
            else
            {
                consecutiveCounter = 0;
            }
        }

        return false;        
    } 
    
    public boolean isWinner(int x, int y, Symbol symbol)
    {
        return winningHorizontalRow(x, y, symbol) || winningVerticalRow(x, y, symbol);
        
    }

}
