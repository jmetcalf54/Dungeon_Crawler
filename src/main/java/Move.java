/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Move action
 */

public class Move extends Action {
    private int doorIndex;

    /**
     * Provides opportunity to move forward into dungeon if no monster.
     *
     * @param dungeon makes sure action is added to specifically dungeon
     * @param doorIndex to allow to check if you can move to the door
     *                  based on if there is a monster or not in the list
     *                  of actions
     */
    public Move(Dungeon dungeon, int doorIndex){
        super(dungeon);
        this.doorIndex = doorIndex;

    }

    @Override
    public void execute(){
        dungeon.moveToChamber(doorIndex);
    }

    /**
     * Provides code that action has been executed
     *
     * @return string that your are moving forward
     */
    @Override
    public String toString(){
        return "Move through door" + doorIndex;
    };

}
