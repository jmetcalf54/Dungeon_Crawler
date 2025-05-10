/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates monster to guard doors
 */

public class Monster {
    private String type;
    private int strength;
    private int craft;
    private int hp;

    /**
     * Constructs Character object with provided stats.
     *
     * @param type is type of monster
     * @param strength is monster's given strength
     * @param craft is monster's given craft
     * @param hp is monster's given health
     */
    public Monster(String type, int strength, int craft, int hp){
        this.type = type;
        this.strength = strength;
        this.craft = craft;
        this.hp = hp;
    }

    /**
     * Returns the strength of the monster
     *
     * @return strength level of monster
     */
    public int getStrength(){
        return strength;
    }

    /**
     * Returns the craft of the monster
     *
     * @return the craft level of monster
     */
    public int getCraft(){
        return craft;
    }

    /**
     * Returns the hp of the monster
     *
     * @return the hp of monster
     */
    public int getHealth(){
        return hp;
    }

    /**
     * Sets the HP of the monster if taken damage
     *
     * @param newHP new health points after
     *              successful attack
     */
    public void setHealth(int newHP){
        hp = newHP;
    }
}
