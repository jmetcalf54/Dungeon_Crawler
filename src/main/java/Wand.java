/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates item wand
 */

class Wand extends Item {
    private String nameOfItem;
    private int strength;
    private int craft;

    /**
     * Constructs bow object with preset stats.
     */

    public Wand(){
        super("Wand",0,2);
    }
}
