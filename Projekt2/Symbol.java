package Projekt2;

public enum Symbol 
{
    EMPTY('-'),
    X('X'),
    O('O');

    //Symbol to print on the board
    private final char symbol;

    private Symbol(char symbol)
    {
        this.symbol = symbol;
    }

    public char getSymbol()
    {
        return symbol;
    }
}
