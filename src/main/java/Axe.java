/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates item axe
 */

class Axe extends Item {
    private String nameOfItem;
    private int strength;
    private int craft;

    /**
     * Constructs Axe object with preset stats.
     */

    public Axe(){
        super("Axe",2,0);
    }
}
