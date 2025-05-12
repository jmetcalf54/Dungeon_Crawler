/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Fight action
 */

public class Fight extends Action {
    private final int doorIndex;

    /**
     * Provides option to fight monster if there is one.
     *
     * @param dungeon makes sure action is added to specifically dungeon
     * @param doorIndex makes sure that the player is fighting the monster
     *                  at the correct door
     */
    public Fight(Dungeon dungeon, int doorIndex){
        super(dungeon);
        this.doorIndex = doorIndex;
    }

    @Override
    public void execute(){
        dungeon.fighting(doorIndex);
    }

    /**
     * Provides code that action has been executed
     *
     * @return string that you are fighting the monster
     */
    @Override
    public String toString(){
        return "Fighting " +
                dungeon.getCurrentChamber().getDoors().get(doorIndex)
                        .getMonster().getName() + " at door " + doorIndex;
    }

}
