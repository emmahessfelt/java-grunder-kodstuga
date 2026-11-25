package Projekt1;
import java.util.ArrayList;
import java.util.List;

public class Player 
{
    private String name;
    private int points;
    private List<Die> dice = new ArrayList<Die>();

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

    //This method is used for getting all the dice for one player. If there is only one player, the list will only contain one dice.
    public List<Die> getDice() 
    {
        return dice;
    }

    public void setDice(List<Die> dice) 
    {
        this.dice = dice;
    }

    //This method rolls all the dice for one player.
    public void rollDice()
    {
        for (Die die : dice)
        {
            die.roll();
        } 
    }

    //This method is used for both oneplayer guessing game and the multiplayer game. In the one player game the input will be one 
    //and in the multiplayer game the input will be the sum of the dice.
    public void increaseScore(int score)
    {
        points += score;
    }  

    //This method is useful during development and testing. Requires the method printDie in class Die.
    public void printPlayer()
    {
        System.out.println("Name: " + name);
        System.out.println("Points: " + points);
        for (Die die : dice)
        {
            die.printDie();
        }
    }

    public int getSumOfDice()
    {
        int sumOfDice = 0;
        for (Die die : dice)
        {
            sumOfDice += die.getCurrentRoll();
        }

        return sumOfDice;
    }

    
}
