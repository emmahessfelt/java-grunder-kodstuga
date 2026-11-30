package Projekt2;

/**
 * Stores configuration values for the game, such as the board size
 * and the number of symbols needed to win
 */
public class Config {
    public static final int BOARD_SIZE = 5;
    public static final int WIN_LENGTH = 3;

    /**
     * Prevents creating Config objects.
     * This class only contains static constants.
     */
    private Config() {

    }
}

