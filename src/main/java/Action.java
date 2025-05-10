/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Creates abstract Action class as superclass
 * for other classes(Action classes)
 */

public abstract class Action {
    protected Dungeon dungeon;

    public Action(Dungeon dungeon){
        this.dungeon = dungeon;
    }

    public abstract void execute();

    @Override
    public abstract String toString();

}
