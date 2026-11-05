package Projekt1;
import java.util.ArrayList;
import java.util.Scanner;

public class DiceGame implements Menu 
{       
    public static void main(String[] args) 
    {
        ArrayList<Player> players = new ArrayList<>();
        int numberOfTurns;
        boolean quit = false;
        int menuChoice;
        Menu.createMenu();
        Scanner scanner = new Scanner(System.in);

        while(!quit)
        {
            Menu.printMenu();
            menuChoice = scanner.nextInt();
            switch (menuChoice)
            {
                case 1:
                    players = OnePlayerSetup(scanner);
                    numberOfTurns = createTurns(scanner);
                    playOneTurnOnePlayerGame(scanner, players);
                    break;
                case 2:
                    players = createPlayers(scanner);
                    createDices(scanner, players);
                    numberOfTurns = createTurns(scanner);
                    break;
                case 3:
                    quit = true;
                    break;
            }

        }      
    
    }   
    
    private static ArrayList<Player> createPlayers(Scanner scanner)
    {
        String name = "";
        int counter = 1;
        System.out.println("How many players?");
        int nofPlayers = scanner.nextInt();
        ArrayList<Player> players = new ArrayList<>();
        scanner.nextLine();
        
        for (int i = 0; i < nofPlayers; i++)
        {
            System.out.println("Player " + counter + ": What is your name?");
            name = scanner.nextLine();
            Player player = new Player(name);
            players.add(player);
            counter++;
            player.printPlayer();
        }
        return players;
    }  

    private static int createTurns(Scanner scanner)
    {
        System.out.println("How many turns do you want to play?");
        int numberOfTurns = scanner.nextInt();
        return numberOfTurns;
    }

    private static void createDices(Scanner scanner, ArrayList<Player> players)
    {
       
        System.out.println("How many dices per player?");
        int numberOfDices = scanner.nextInt();
        ArrayList<Die> dices = new ArrayList<>(numberOfDices);   
        scanner.nextLine();      
        System.out.println("How many sides do you want for the dices?");
        int numberOfSides = scanner.nextInt();
        
        for (int i = 0; i < numberOfDices; i++)
        {
            Die dice = new Die(numberOfSides);
            dices.add(dice);
            dice.setNumberOfSides(numberOfSides);
            System.out.println("Nu skapar jag en tärning med " + numberOfSides + "sidor.");
        }
        
        for (Player player : players)
        {
            player.setDices(dices);
            System.out.println("Nu lägger jag till en lista med tärningar för varje spelare.");
            player.printPlayer();
        }
        
    }

    private static ArrayList<Player> OnePlayerSetup(Scanner scanner)
    {
        String name = "";
        ArrayList<Player> players = new ArrayList<>();
        //Consumes earlier input
        scanner.nextLine();
        System.out.println("What is your name?");
        name = scanner.nextLine();
        Player player = new Player(name);        
        players.add(player);
        //scanner.nextLine();
        
        System.out.println("How many sides do you want for your dice?");
        int numberOfSides = scanner.nextInt();
        Die dice = new Die(numberOfSides);
        ArrayList<Die> dices = new ArrayList<>();
        dices.add(dice);        
        System.out.println("Nu skapar jag en tärning med " + numberOfSides + " sidor.");
        player.setDices(dices);
        player.printPlayer();
        return players;

    }

    private static void playOneTurnMultiPlayerGame()
    {

    }

    private static void playOneTurnOnePlayerGame(Scanner scanner, ArrayList<Player> players)
    {
        Die dice = players.get(0).getDices().get(0);
        int numberOfSides = dice.getNumberOfSides();
        System.out.println("Guess the next roll (1-" + numberOfSides + ") :");
        int guess = scanner.nextInt();
        dice.roll();
        System.out.println("You rolled a " + dice.getCurrentRoll());
        if (dice.getCurrentRoll() == guess)
        {
            System.out.println("You guessed correct! You get 1 point.");            
        }
        else
        {
            System.out.println("You guessed wrong!");
        }
        System.out.println("You have " + players.get(0).getPoints() + " points.");

    }
}


