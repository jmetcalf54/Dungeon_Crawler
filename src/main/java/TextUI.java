import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */


public class TextUI {
    public void play(Dungeon d){
        while(!d.isFinished()){
            print(d);
            Action a = ask(d);
            a.execute();
        }
    }

    /** Print the current room of the dungeon*/
    private void print(Dungeon d){
        Chamber r = d.getCurrentChamber();
        StringBuilder s = new StringBuilder();
        System.out.println("\n\n");
        s.append("You are in a chamber with " + r.getDoors().size()
                + " doors\n");
        s.append("There are " + r.getItems().size() +
                " items in the chamber\n");

        List<Door> doors = r.getDoors();
        for (int i = 0; i < doors.size(); i++) {
            Door door = doors.get(i);
            Monster m = door.getMonster();
            s.append("Door " + i + ": ");
            if (m != null) {
                s.append("Monster: " + m.getName()
                        + " [Strength: " + m.getStrength()
                        + ", Craft: " + m.getCraft()
                        + ", Health: " + m.getHealth() + "]\n");
            } else {
                s.append("No monster guarding.\n");
            }
        }

        System.out.println(s);
    }
    /** Asks the user for an action*/
    private Action ask(Dungeon d){
        StringBuilder s = new StringBuilder();
        s.append("Here are your options:\n");
        List<Action> actions = d.getActions();
        for (int i = 0; i < actions.size(); i ++){
            Action a = actions.get(i);
            s.append("\t" + i + ": " + a.toString() + "\n");
        }
        System.out.println(s);

        // ask for action
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in));
        try{
            int command = Integer.parseInt(reader.readLine());
            return actions.get(command);
        }catch (IOException | NumberFormatException e){
            return new PrintError(d, e);
        }catch (IndexOutOfBoundsException e) {
            return new PrintError(d, new IOException("Invalid menu index: " + e.getMessage()));
        }
    }
}
