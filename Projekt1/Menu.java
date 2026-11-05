package Projekt1;
import java.util.HashMap;
import java.util.Map;

public interface Menu 
{
    Map<Integer, String> menu = new HashMap<>();

    public static void createMenu()
    {
        menu.put(1, "Play one player game");
        menu.put(2, "Play multiplayer game");
        menu.put(3, "Quit");        
    }

    public static void printMenu()
    {
        System.out.println("Select an option from the menu (1-3):");
        for (int choice : menu.keySet()) 
        {
            System.out.println(choice + " " + menu.get(choice));
        }
    }
}
