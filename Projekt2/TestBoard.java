package Projekt2;

public class TestBoard 
{
    //Number of squares on the board
    private static final int BOARDSIZE = 5; 
    //Number of symbols in a row required to win
    //private static final int ROW_LENGTH = 3; 
    public static void main(String[] args) 
    {
        Board board = new Board();
        board.printBoard();

        board.setSquare(0, 0, Symbol.X);
        board.setSquare(0, 1, Symbol.X);
        board.setSquare(0, 2, Symbol.X);
        //board.setSquare(0, 3, Symbol.X);
        //board.setSquare(0, 4, Symbol.X);
        board.printBoard();

        

        board.getSquare(3,2);
        board.printBoard();

        //System.out.println(board.isSquareFree(1, 1));
        //System.out.println(board.isSquareFree(2, 2));
        System.out.println(board.isMoveValid(2,2));
        System.out.println(board.isMoveValid(0,3));
        System.out.println(board.isMoveValid(1,2));
        System.out.println(board.isMoveValid(3  ,1));

        board.isWinner(0, 1, Symbol.X);
    }
}