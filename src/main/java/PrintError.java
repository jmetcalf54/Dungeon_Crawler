import java.io.IOException;

/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */


/**
 * Creates error class to print out
 * if player cannot do action with
 * number that is input
 */

public class PrintError extends Action {
    private IOException error;

    /**
     * Constructs Character object with provided stats.
     *
     * @param dungeon is name of the dungeon
     * @param e is the error that is presented
     */
    public PrintError(Dungeon dungeon, IOException e) {
        super(dungeon);
        this.error = e;
    }

    @Override
    public void execute() {
        System.out.println("Invalid input: " + error.getMessage());
    }

    @Override
    public String toString() {
        return "Invalid action";
    }

}
