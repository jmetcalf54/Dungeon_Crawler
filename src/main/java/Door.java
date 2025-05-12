/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates character door class
 * to make instance of the doors
 */

public class Door {
    private final Chamber from;
    private final Chamber to;
    private Monster monster;

    /**
     * Constructs Door that doesn't have monster guarding.
     *
     * @param from is which chamber the door led from
     * @param to is where the door leads
     */
    public Door(Chamber from, Chamber to) {
        this.from = from;
        this.to = to;
        this.monster = null;
    }

    /**
     * Constructs Door that has monster guarding.
     *
     * @param from is which chamber the door led from
     * @param to is where the door leads
     * @param monster is added if there is a
     *                monster guarding door
     */
    public Door(Chamber from, Chamber to, Monster monster) {
        this(from, to);
        this.monster = monster;
    }

    /**
     * Static method helper that
     * constructs Door that doesn't have monster guarding.
     * Also adds door to Chambers provided
     *
     * @param from is which chamber the door led from
     * @param to is where the door leads
     */
    public static void connect(Chamber from, Chamber to) {
        Door door = new Door(from, to);
        from.addDoor(door);
        to.addDoor(door);
    }

    /**
     * Static method helper that
     * constructs Door that has monster guarding.
     * Also adds door to Chambers provided
     *
     * @param from is which chamber the door led from
     * @param to is where the door leads
     * @param monster is added if there is a
     *                monster guarding door
     */
    public static void connect(Chamber from, Chamber to, Monster monster) {
        Door door = new Door(from, to, monster);
        from.addDoor(door);
        to.addDoor(door);
    }

    /**
     * Returns the monster of the door, if applicable,
     * otherwise it is null
     *
     * @return the monster of the door
     */
    public Monster getMonster(){
        return monster;
    }

    /**
     * Returns the where the door leads to
     *
     * @return the chamber the door leads to
     */
    public Chamber getToDoor(){
        return to;
    }

    /**
     * Returns the where the door leads from,
     * helps  to go backwards from current location,
     * if requested
     *
     * @return the chamber the door leads from
     */
    public Chamber getFromDoor(){
        return from;
    }

    /**
     * Helps to set up if new monster is added
     * or, more importantly, helps to get rid
     * of monsters by setting it null
     *
     * @param newMonster is used to set the monster
     *                   if one is added or taken away
     */
    public void setMonster(Monster newMonster){
        monster = newMonster;
    }
}
