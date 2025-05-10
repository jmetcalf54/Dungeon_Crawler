/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates monster to guard doors
 */

public class Monster extends Character {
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
        super(type,strength,craft,hp);
    }

}
