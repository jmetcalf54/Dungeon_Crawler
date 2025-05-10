/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Fight action
 */

public class Fight extends Action {

    /**
     * Constructs Character object with provided stats.
     *
     * @param dungeon makes sure action is added to specifially dungeon
     */
    public Fight(Dungeon dungeon){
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
