package Projekt1;
import java.util.Random;

public class Die 
{
    private int numberOfSides;
    private int currentRoll;
    private Random random = new Random();

    Die(int numberOfSides)
    {
        this.numberOfSides = numberOfSides;
        currentRoll = 1;
    }

    public int getNumberOfSides() 
    {
        return numberOfSides;
    }

    public void setNumberOfSides(int numberOfSides) 
    {
        this.numberOfSides = numberOfSides;
    }

    public int getCurrentRoll() 
    {
        return currentRoll;
    }  

    //This method is also a setter for currentRoll
    public void roll()
    {
        currentRoll = random.nextInt(1, 7);
        System.out.println(currentRoll);
    } 
    
    //This method is useful during development and testing
    public void printDie()
    {
        System.out.println("Number of sides: " + numberOfSides + " Current roll: " + currentRoll);
    }

}
