package Projekt2;

public class Board 
{
    //Multidimensional array containing all squares for the board
    private Symbol[][] board;
    //TODO #1: Skapa variabler
    //TODO #2: Metod för att skapa brädet
    //TODO #2.5: Metod för att rita ut brädet
    //TODO #3: Metod för att kontroller om en ruta är ledig
    //TODO #4: Metod för att kontrollera om någon har fått exempelvis 3 i rad

    Board(int boardSize)
    {
        this.board = new Symbol[boardSize][boardSize];            
        for (int i = 0; i < board.length; i++)
        {
            for (int j = 0; j < board.length; j++)
            board[i][j] = Symbol.EMPTY;
        }
    }    

    public Symbol[][] getBoard()
    {
        return board;
    }

    public void drawBoard()
    {
        for (int i = 0; i < board.length; i++)
        {        
            
            for (int j = 0; j < board.length; j++)
            {
                System.out.print("[" + board[i][j].getSymbol() + "]");
            }
            System.out.print("\n");
            
        }
    }

}
