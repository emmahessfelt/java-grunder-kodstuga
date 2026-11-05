package Projekt1;
import java.util.ArrayList;

public class Player 
{
    private String name;
    private int points;
    private ArrayList<Die> dices = new ArrayList<Die>();

    Player(String name)
    {
        this.name = name;
        this.points = 0;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public int getPoints() 
    {
        return points;
    }

    public void setPoints(int points) 
    {
        this.points = points;
    }

    public ArrayList<Die> getDices() 
    {
        return dices;
    }

    public void setDices(ArrayList<Die> dices) 
    {
        this.dices = dices;
    }

    public void rollDices()
    {
        for (Die dice : dices)
        {
            dice.roll();
        } 
    }

    public void increaseScore(int score)
    {
        points += score;
    }

    /*public void addDie(int numberOfSides)
    {
        Die newDice = new Die(numberOfSides);        
        dices.add(newDice);
    }*/

    //This method is useful during development and testing. Requires the method printDie in class Die.
    public void printPlayer()
    {
        System.out.println("Name: " + name);
        System.out.println("Points: " + points);
        for (Die dice : dices)
        {
            dice.printDie();
        }
    }

    
}
