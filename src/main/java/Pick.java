/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Pick action
 */

public class Pick extends Action {

    /**
     * Provides opportunity to pick up item if
     * there is one in chamber.
     *
     * @param dungeon makes sure action is added to specifically dungeon
     */
    public Pick(Dungeon dungeon){
        super(dungeon);
    }

    @Override
    public void execute(){

    }

    @Override
    public String toString(){
        return "Hello";
    };

}
