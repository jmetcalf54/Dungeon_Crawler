import java.util.ArrayList;
import java.util.List;

/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */


/**
 * Creates character chamber class
 * to make instance of chambers
 */

public class Chamber {
    private List<Door> doors = new ArrayList<>();
    private List<Item> items = new ArrayList<>();

    /**
     * Basic constructor
     */
    public Chamber(){}

    /**
     * Constructor that takes item as parameter
     *
     * @param item creates a Chamber with an item
     */
    public Chamber(Item item){
        items.add(item);
    }

    /**
     * Adds door to chamber
     *
     * @param door
     */
    public void addDoor(Door door) {
        doors.add(door);
    }

    /**
     * Returns list of doors
     *
     * @return the list of doors
     */
    public List<Door> getDoors() {
        return doors;
    }

    /**
     * Returns item if it has one.
     *
     * @return item if it has one
     */
    public List<Item> getItems() {
        return items;
    }


}
