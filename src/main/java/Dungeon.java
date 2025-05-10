/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates character dungeon class
 * to make instance of the dungeon
 */

public class Dungeon {
    private Character player;
    private Chamber initChamber;
    private Chamber finalChamber;

    /**
     * Constructs Dungeon object with provided player,
     * first chamber, and last chamber.
     *
     * @param player is name of character
     * @param initChamber is the first chamber in the dungeon
     * @param finalChamber is the last chamber in the dungeon
     */
    public Dungeon(Character player, Chamber initChamber, Chamber finalChamber){
        this.player = player;
        this.initChamber = initChamber;
        this.finalChamber = finalChamber;
    }

    public Chamber getCurrentChamber(){
        return null;
    }


}
