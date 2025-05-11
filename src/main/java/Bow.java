/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates item bow
 */

class Bow extends Item {
    private String nameOfItem;
    private int strength;
    private int craft;

    /**
     * Constructs bow object with preset stats.
     */

    public Bow(){
        super("Bow",1,1);
    }
}
