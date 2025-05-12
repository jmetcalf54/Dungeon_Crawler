import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */


public class Game {
    public static void main(String[] agrs){
        String[] characterOptions = {"Wizard", "Warrior", "Ranger"};
        System.out.println("Choose your character:");
        for (int i = 0; i < characterOptions.length; i++) {
            System.out.println("\t" + i + ": " + characterOptions[i]);
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Character player = null;
        try {
            int choice = Integer.parseInt(reader.readLine());
            switch (choice) {
                case 0 -> player = new Wizard("Gandalf");
                case 1 -> player = new Warrior("Alexander the Great");
                case 2 -> player = new Ranger("Legolas");
                default -> {
                    System.out.println("Invalid choice. Defaulting to Wizard.");
                    player = new Wizard("Gandalf");
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Input error. Defaulting to Wizard.");
            player = new Wizard("Gandalf");
        }
        // initialize some chambers
        Chamber[] chambers = new Chamber[]{
                new Chamber(),
                new Chamber(new Axe()),
                new Chamber(new Shield()),
                new Chamber(new Wand()),
                new Chamber()
        };

        // connect the chambers with doors
        Door.connect(chambers[0], chambers[1]);
        Door.connect(chambers[1], chambers[2],
                new Monster("Goblin",1,0,3));
        Door.connect(chambers[2], chambers[3],
                new Monster("Spider",3,0,5));
        Door.connect(chambers[3], chambers[4]);

        // Character player = new Wizard("Gandalf");

        // initialize the dungeon with the player, entry chamber,
        // and goal chamber
        Dungeon d = new Dungeon(player, chambers[0], chambers[4]);

        TextUI ui = new TextUI();

        ui.play(d);
    }

}
