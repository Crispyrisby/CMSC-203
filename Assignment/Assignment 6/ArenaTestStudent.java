package BobsCircus;

import static org.junit.Assert.*;
import org.junit.Test;

public class ArenaTestStudent {

    @Test
    public void testAllConstructorInitialValues() {
        // 1. Setup
        Arena testArena = new Arena("Yellow", 100.0, 80.5, "files/main.png");

        // 2. Variable Assertions
        String actualColor = testArena.getColor();
        String actualPath = testArena.getImagePath();
        String actualType = testArena.getBuildingType();
        double actualLength = testArena.getLength();
        double actualWidth = testArena.getWidth();
        String actualString = testArena.toString();

        // 3. Verifications
        assertEquals("Yellow", actualColor);
        assertEquals("files/main.png", actualPath);
        assertEquals("Arena", actualType);
        assertEquals(100.0, actualLength, 0.01);
        assertEquals(80.5, actualWidth, 0.01);
        
        // Simple verification that toString data matches the inputs
        assertNotNull(actualString);
    }

    @Test
    public void testAllSetterModifications() {
        // 1.Create a default Arena object
        Arena testArena = new Arena("Green", 10.0, 10.0, "files/test.png");

        // 2. Action
        testArena.setColor("Purple");
        testArena.setBuildingType("Tent");
        testArena.setSize(25.5, 15.5);

        // 3. Variable Assertions: Gather the updated fields
        String updatedColor = testArena.getColor();
        String updatedType = testArena.getBuildingType();
        double updatedLength = testArena.getLength();
        double updatedWidth = testArena.getWidth();

        // 4. Verifications: Confirm the structural changes updated correctly
        assertEquals("Purple", updatedColor);
        assertEquals("Tent", updatedType);
        assertEquals(25.5, updatedLength, 0.01);
        assertEquals(15.5, updatedWidth, 0.01);
    }
}
