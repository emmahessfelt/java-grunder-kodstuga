package Projekt1;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class DiceGame 
{       
    public static void main(String[] args) 
    {
        List<Player> players = new ArrayList<>();
        
        int numberOfTurns = 1;
        boolean quit = false;
        
        int menuChoice = 0;
        Menu menu = new Menu();
        menu.createMenu();

        Scanner scanner = new Scanner(System.in);

        //Continue the loop as long as the user doesn't select Quit
        while(!quit)
        {
            menu.printMenu();
            menuChoice = scanner.nextInt();

            switch (menuChoice)
            {
                //Play one player game
                case 1:
                    players = OnePlayerSetup(scanner);
                    numberOfTurns = createTurns(scanner);
                    playOneTurnOnePlayerGame(scanner, players);
                    break;
                //Play multiplayer game
                case 2:
                    players = createPlayers(scanner);
                    createDice(scanner, players);
                    numberOfTurns = createTurns(scanner);
                    break;
                //Quit
                case 3:
                    quit = true;
                    break;
                default:
                    break;
            }

        }      
    
    }   
    
    private static List<Player> createPlayers(Scanner scanner)
    {
        String name = "";
        //Conter to be used in text to print the correct number for the player.
        int counter = 1;

        System.out.println("How many players?");
        int nofPlayers = scanner.nextInt();

        List<Player> players = new ArrayList<>();

        //Consumes earlier input
        scanner.nextLine();
        
        //Create new object Player and add player to ArrayList players and set name for each player.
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

    //Creates a list of dice. The dice have the number of sides that the user selects.
    //Then adds the dice list to each player in player list.
    private static void createDice(Scanner scanner, List<Player> players)
    {
       
        System.out.println("How many dice per player?");
        int numberOfDice = scanner.nextInt();
        
        List<Die> dice = new ArrayList<>(numberOfDice);   
        
        //Consumes earlier input
        scanner.nextLine();   
           
        System.out.println("How many sides do you want for the dice?");
        int numberOfSides = scanner.nextInt();
        
        //Creates a list of dice with the correct number of sides
        for (int i = 0; i < numberOfDice; i++)
        {
            Die die = new Die(numberOfSides);
            dice.add(die);
            die.setNumberOfSides(numberOfSides);
            System.out.println("Nu skapar jag en tärning med " + numberOfSides + "sidor.");
        }
        
        //Adds the dice list to each player in player list
        for (Player player : players)
        {
            player.setDice(dice);
            System.out.println("Nu lägger jag till en lista med tärningar för varje spelare.");
            player.printPlayer();
        }
        
    }

    //Creates player and die for one player game.
    //Using the same player list and the same dice list as the multiplayer game.
    //There is only one player in the player list and only one die in the dice list
    private static List<Player> OnePlayerSetup(Scanner scanner)
    {
        String name = "";
        List<Player> players = new ArrayList<>();
        
        //Consumes earlier input
        scanner.nextLine();
        System.out.println("What is your name?");
        name = scanner.nextLine();
        Player player = new Player(name);        
        players.add(player);        
        
        System.out.println("How many sides do you want for your die?");
        int numberOfSides = scanner.nextInt();
        
        //Creates new die
        Die die = new Die(numberOfSides);
        
        //Creates dice list
        List<Die> dice = new ArrayList<>();
        //Adds dice to dice list
        dice.add(die);        
        System.out.println("Nu skapar jag en tärning med " + numberOfSides + " sidor.");
        
        //Adds dice list(with one die) to player
        player.setDice(dice);
        player.printPlayer();
        
        //returns player list with only one player in the list
        return players;

    }

    private static void playOneTurnMultiPlayerGame()
    {

    }

     //Completes one turn of a one player guessing game
    private static void playOneTurnOnePlayerGame(Scanner scanner, List<Player> players)
    {
        //Get the die for the only player. 
        //The player is the first player in the player list and the die is the firs die in the dice list.
        Die die = players.get(0).getDice().get(0);
        int numberOfSides = die.getNumberOfSides();
        
        System.out.println("Guess the next roll (1-" + numberOfSides + ") :");
        int guess = scanner.nextInt();
        die.roll();
        System.out.println("You rolled a " + die.getCurrentRoll());

        if (die.getCurrentRoll() == guess)
        {
            System.out.println("You guessed correct! You get 1 point.");   
            players.get(0).increaseScore(1);     
        }
        else
        {
            System.out.println("You guessed wrong!");
        }
        System.out.println("You have " + players.get(0).getPoints() + " points.");

    }
}


