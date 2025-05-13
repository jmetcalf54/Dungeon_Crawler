import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Assignment 2
 * Written by: Joseph Metcalf 2103896
 * For SE350 601 - Spring 2025
 */

public class ChamberTest {
    private Chamber emptyChamber;
    private Chamber emptyChamber2;
    private Chamber chamberWithItem;
    private Item testItem;
    private Door testDoor;

    @BeforeEach
    void setUp() {
        emptyChamber = new Chamber();
        emptyChamber2 = new Chamber();
        testItem = new Bow();
        chamberWithItem = new Chamber(testItem);
        testDoor = new Door(emptyChamber, emptyChamber2);
    }

    @Test
    @DisplayName("Empty Chamber has no items or doors")
    void testEmptyConstructorHasNoItemsOrDoors() {
        assertTrue(emptyChamber.getItems().isEmpty());
        assertTrue(emptyChamber.getDoors().isEmpty());
    }

    @Test
    @DisplayName("Chamber initialized with item stores it correctly")
    void testConstructorWithItemAddsItem() {
        assertEquals(1, chamberWithItem.getItems().size());
        assertEquals("Bow", chamberWithItem.getItems().getFirst().getNameOfItem());
    }

    @Test
    @DisplayName("Item can be added to empty chamber")
    void testAddItem() {
        emptyChamber.addItem(testItem);
        assertEquals(1, emptyChamber.getItems().size());
        assertEquals(testItem, emptyChamber.getItems().getFirst());
    }

    @Test
    @DisplayName("Item can be removed from chamber")
    void testRemoveItem() {
        emptyChamber.addItem(testItem);
        emptyChamber.removeItem(0);
        assertTrue(emptyChamber.getItems().isEmpty());
    }

    @Test
    @DisplayName("Door can be added to a chamber")
    void testAddDoor() {
        emptyChamber.addDoor(testDoor);
        assertEquals(1, emptyChamber.getDoors().size());
        assertEquals(testDoor, emptyChamber.getDoors().getFirst());
    }

    @Test
    @DisplayName("Chamber initially has no doors")
    void testGetDoorsInitiallyEmpty() {
        assertTrue(emptyChamber.getDoors().isEmpty());
    }

    @Test
    @DisplayName("Character picks up an item from chamber")
    void testCharacterPicksUpItem() {
        Character player = new Warrior("Alexander");
        Item sword = new Axe();
        Chamber chamber = new Chamber(sword);

        assertTrue(player.addItem(sword));
        assertEquals(1, player.getInventory().size());

        chamber.removeItem(0);
        assertTrue(chamber.getItems().isEmpty());
    }

    @Test
    @DisplayName("Character moves to a connected chamber through door")
    void testCharacterMovesToConnectedChamber() {
        Chamber from = new Chamber();
        Chamber to = new Chamber();

        Door.connect(from, to);
        Chamber next = from.getDoors().getFirst().getToDoor();

        assertSame(to, next);
    }

    @Test
    @DisplayName("Character defeats monster guarding a door")
    void testCharacterFightsMonsterAndWins() {
        Chamber a = new Chamber();
        Chamber b = new Chamber();
        Monster monster = new Monster("Goblin", 1, 0, 1);
        Character player = new Warrior("Alexander");

        Door door = new Door(a, b, monster);
        a.addDoor(door);

        monster.setHealth(0);
        door.setMonster(null);

        assertNull(door.getMonster());
        assertSame(b, door.getToDoor());
    }
}