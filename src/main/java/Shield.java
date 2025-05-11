/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates item shield
 */

class Shield extends Item {
    private String nameOfItem;
    private int strength;
    private int craft;

    /**
     * Constructs shield object with preset stats.
     */

    public Shield(){
        super("Shield",1,0);
    }
}
