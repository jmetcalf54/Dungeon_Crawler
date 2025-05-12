/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

/**
 * Pick action
 */

public class Pick extends Action {
    private final int itemIndex;

    /**
     * Provides opportunity to pick up item if
     * there is one in chamber.
     *
     * @param dungeon makes sure action is added to specifically dungeon
     * @param itemIndex adds what the index of the item is to make sure
     *                  correct item is picked up
     */
    public Pick(Dungeon dungeon, int itemIndex){
        super(dungeon);
        this.itemIndex = itemIndex;
    }

    @Override
    public void execute(){
        dungeon.pickItem(itemIndex);
    }

    /**
     * Provides code that action has been executed
     *
     * @return string that you are picking up the item
     */
    @Override
    public String toString(){
        return "Pick up item " + dungeon.getCurrentChamber()
                .getItems().get(itemIndex).getNameOfItem();
    }

}
