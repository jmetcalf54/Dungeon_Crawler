/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Move action
 */

public class Move extends Action {

    /**
     * Provides opportunity to move forward into dungeon if no monster.
     *
     * @param dungeon makes sure action is added to specifically dungeon
     */
    public Move(Dungeon dungeon){
        super(dungeon);
    }

    @Override
    public void execute(){
        dungeon.moveToChamber();
    }

    /**
     * Provides code that action has been executed
     *
     * @return string that you are moving forward
     */
    @Override
    public String toString(){
        return "Move through door";
    }

}
