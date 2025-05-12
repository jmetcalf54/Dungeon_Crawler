/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates item abstract class to be used
 * to create other types
 */

public abstract class Item {
    protected String nameOfItem;
    protected int strength;
    protected int craft;

    /**
     * Constructs Item object with provided stats.
     *
     * @param nameOfItem makes sure the item is named so that it can
     *                   be picked up
     * @param strength creates how much strength added to character
     * @param craft creates how much craft added to character
     */

    public Item(String nameOfItem, int strength, int craft){
        this.nameOfItem = nameOfItem;
        this.strength = strength;
        this.craft = craft;
    }

    /**
     * Returns the name of the item
     *
     * @return strength level of item
     */
    public String getNameOfItem() {
        return nameOfItem;
    }

    /**
     * Returns the strength of the item
     *
     * @return strength level of item
     */
    public int getStrength() {
        return strength;
    }

    /**
     * Returns the craft of the item
     *
     * @return craft level of item
     */
    public int getCraft() {
        return craft;
    }
}
