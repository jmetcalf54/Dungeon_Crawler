/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates character abstract class to be used
 * to create other types
 */

abstract class Character {
    protected String name;
    protected int strength;
    protected int craft;
    protected int hp;

    /**
     * Constructs a matrix with the given number of rows and columns.
     *
     * @param name is name of character
     * @param strength is preset character type's strength
     * @param craft is preset character type's craft
     * @param hp is preset character type's health
     */
    public Character(String name, int strength,
                     int craft, int hp){
        this.name = name;
        this.strength = strength;
        this.craft = craft;
        this.hp = hp;
    }
}
