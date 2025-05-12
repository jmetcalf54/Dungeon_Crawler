import java.util.ArrayList;
import java.util.List;

/*
  Assignment 2
  Written by: Joseph Metcalf 2103896
  For SE350 601 - Spring 2025
 */

/**
 * Creates character abstract class to be used
 * to create other types
 */

public abstract class Character {
    protected String name;
    protected int strength;
    protected int craft;
    protected int hp;
    private List<Item> inventory = new ArrayList<>(2);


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
     * Returns the inventory of the character
     *
     * @return the inventory of the character
     */
    public List<Item> getInventory(){
        return inventory;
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

    /**
     * Sets the craft of the character when picking up item
     *
     * @param newCraft added craft after picking up
     *                 new item
     */
    public void setNewItemCraft(int newCraft){
        craft = getCraft() + newCraft;
        System.out.println("New craft set at: " + getCraft());
    }

    /**
     * Sets the strength of the character when picking up item
     *
     * @param newStrength added strength after picking up
     *                 new item
     */
    public void setNewItemStrength(int newStrength){
        strength = getStrength() + newStrength;
        System.out.println("New strength set at: " + getStrength());
    }

    /**
     * Adds item if the player has space in Inventory
     *
     * @param item provides what item is being added
     */
    public boolean addItem(Item item) {
        if (inventory.size() >= 2) {
            System.out.println(name + "'s inventory is full. Cannot pick up " + item.getNameOfItem());
            return false;
        }
        inventory.add(item);
        System.out.println(name + " picked up: " + item.getNameOfItem());
        return true;
    }

}
