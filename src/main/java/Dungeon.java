import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.Random;

/*
  Assignment 2
  Written by: Joseph Metcalf 2103896
  For SE350 601 - Spring 2025
 */

/**
 * Creates character dungeon class
 * to make instance of the dungeon
 */

public class Dungeon {
    private final Character player;
    private final Chamber initChamber;
    private final Chamber finalChamber;
    private Chamber currChamber;
    private Stack<Chamber> chamberHistory = new Stack<>();
    Random rand = new Random();

    /**
     * Constructs Dungeon object with provided player,
     * first chamber, and last chamber.
     *
     * @param player is name of character
     * @param initChamber is the first chamber in the dungeon
     * @param finalChamber is the last chamber in the dungeon
     */
    public Dungeon(Character player, Chamber initChamber, Chamber finalChamber){
        this.player = player;
        this.initChamber = initChamber;
        this.finalChamber = finalChamber;
    }

    /**
     * Returns the current chamber that
     * the player is in.
     *
     * @return the current chamber
     */
    public Chamber getCurrentChamber(){
        if(currChamber == null){
            currChamber = initChamber;
        }
        return currChamber;
    }

    /**
     * Sets the current chamber
     * that the player is in
     *
     * @param currChamber the new current chamber
     */
    public void setCurrentChamber(Chamber currChamber){
        this.currChamber = currChamber;
    }

    /**
     * Allows player to pick up item
     *
     * @param itemIndex is the index of the item
     *                  in the list of items for
     *                  the chamber
     */

    public void pickItem(int itemIndex){
        List<Item> items = getCurrentChamber().getItems();

        if (itemIndex < 0 || itemIndex>= items.size()){
            System.out.println("Int given is not within range");
            return;
        }
        Item item = items.get(itemIndex);
        if(player.addItem(item)){
            int strengthItm = item.getStrength();
            int craftItm = item.getCraft();
            player.setNewItemStrength(strengthItm);
            player.setNewItemCraft(craftItm);
            currChamber.removeItem(itemIndex);
        }
    }

    /**
     * Allows player to fight
     *
     * @param doorIndex pulls the monster
     *                  from the door
     */
    public void fighting(int doorIndex){
         Door door = getCurrentChamber().getDoors().get(doorIndex);
         Monster monster = door.getMonster();

         if(monster == null){
             System.out.println("There is not monster here");
             return;
         }

         if(monster.getStrength() == 0) {
             // Used for craft battle
             int monsterCraft = monster.getCraft();
             int playerCraft = player.getCraft();

             while (monster.getHealth() != 0) {

                 int ranCraftMon = rand.nextInt(1, 7);
                 int ranCraftPlyr = rand.nextInt(1, 7);

                 int totalCraftMonster = monsterCraft + ranCraftMon;
                 int totalCraftPlayer = playerCraft + ranCraftPlyr;

                 System.out.println("Monster rolls: " + ranCraftMon + " (Total: " + totalCraftMonster + ")");
                 System.out.println("Player rolls: " + ranCraftPlyr + " (Total: " + totalCraftPlayer + ")");

                 int craftDifference = totalCraftPlayer - totalCraftMonster;

                 if (totalCraftPlayer >= totalCraftMonster) {
                     System.out.println("Monster has taken " + craftDifference + " damage!");
                     monster.setHealth(monster.getHealth() - craftDifference);
                 } else {
                     System.out.println("Player has taken " + craftDifference + " damage!");
                     player.setHealth(player.getHealth() - craftDifference);
                     if (player.getHealth() <= 0) {
                         System.out.println("You have died. Game over.");
                         System.exit(0);
                     }
                 }
             }
             System.out.println("Monster has been defeated");
             door.setMonster(null);
             return;
         }else {
             // Used for strength battle
             int monsterStrength = monster.getStrength();
             int playerStrength = player.getStrength();

             while (monster.getHealth() > 0) {
                 int ranStrMon = rand.nextInt(1, 7);
                 int ranStrPlyr = rand.nextInt(1, 7);

                 int totalStrMonster = monsterStrength + ranStrMon;
                 int totalStrPlayer = playerStrength + ranStrPlyr;

                 System.out.println("Monster rolls: " + ranStrMon + " (Total: " + totalStrMonster + ")");
                 System.out.println("Player rolls: " + ranStrPlyr + " (Total: " + totalStrPlayer + ")");

                 int strDifference = totalStrPlayer - totalStrMonster;

                 if (totalStrPlayer >= totalStrMonster) {
                     System.out.println("Monster takes " + strDifference + " damage!");
                     monster.setHealth(monster.getHealth() - strDifference);
                 } else {
                     System.out.println("Player takes " + Math.abs(strDifference) + " damage!");
                     player.setHealth(player.getHealth() - Math.abs(strDifference));
                     if (player.getHealth() <= 0) {
                         System.out.println("You have died. Game over.");
                         System.exit(0);
                     }
                 }
             }

             System.out.println("Monster has been defeated");
             door.setMonster(null);
         }
    }

    /**
     * Allows the player to move
     */
    public void moveToChamber(){
        Chamber current = getCurrentChamber();
        List<Door> availableDoors = current.getDoors();

        List<Integer> availableIndices = new ArrayList<>();
        System.out.println("Available doors to go to: ");

        if(currChamber != initChamber) {
            System.out.println("IF YOU WOULD LIKE TO EXIT THIS MENU, PRESS ENTER");
            System.out.println("Previous Chamber door: -1");
            for(int i = 1; i < availableDoors.size(); i++){
                if (availableDoors.get(i).getMonster() == null) {
                    availableIndices.add(i);
                    System.out.println("Door: " + i);
                }
            }
            System.out.println("To go back, type '-1'");
        }else {
            for (int i = 0; i < availableDoors.size(); i++) {
                if (availableDoors.get(i).getMonster() == null) {
                    availableIndices.add(i);
                    System.out.println("Door: " + (i));
                }
            }
        }

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in));
        try {
            String input = reader.readLine();

            if (input == null || input.trim().isEmpty()) {
                System.out.println("You must enter a number.");
                return;
            }

            if (input.equals("-1")) {
                if (!chamberHistory.isEmpty()) {
                    Chamber previousChamber = chamberHistory.pop();
                    setCurrentChamber(previousChamber);
                    System.out.println("You have returned to the previous chamber.");
                } else {
                    System.out.println("No previous chamber to return to.");
                }
                return;
            }

            int command;
            try {
                command = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                return;
            }

            if (!availableIndices.contains(command)) {
                System.out.println("That door is not available (possibly guarded).");
                return;
            }

            chamberHistory.push(current);

            setCurrentChamber(availableDoors.get(command).getToDoor());

        } catch (IOException e) {
            System.out.println(new PrintError(this, e));
        }

    }


    /**
     * Returns the possible actions
     * that the player can do
     *
     * @return the actions of the chamber
     */
    public List<Action> getActions(){
        List<Action> actions = new ArrayList<>();

        Chamber current = getCurrentChamber();

        actions.add(new Move(this));

        for (int i = 0; i < current.getDoors().size(); i++) {
            if (current.getDoors().get(i).getMonster() != null) {
                actions.add(new Fight(this, i));
            }
        }

        for (int i = 0; i < current.getItems().size(); i++) {
            actions.add(new Pick(this, i));
        }

        return actions;
    }

    /**
     * Returns if the game is complete
     *
     * @return if the game is finished
     */
    public boolean isFinished(){
        if(getCurrentChamber() == finalChamber){
                System.out.println("You're a winner!!!");
                return true;
        }
        return false;
    }


}
