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
     * Constructs Character object with provided stats.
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


    /**
     * Returns the name of the character or monster
     *
     * @return name of character(or monster) is given back
     */
    public String getName(){
        return name;
    }

    /**
     * Returns the strength of the character
     *
     * @return strength level of character
     */
    public int getStrength(){
        return strength;
    }

    /**
     * Returns the craft of the character
     *
     * @return the craft level of character
     */
    public int getCraft(){
        return craft;
    }

    /**
     * Returns the hp of the character
     *
     * @return the hp of character
     */
    public int getHealth(){
        return hp;
    }

    /**
     * Sets the HP of the character if taken damage
     *
     * @param newHP new health points after
     *              failed defense
     */
    public void setHealth(int newHP){
        hp = newHP;
    }
}
