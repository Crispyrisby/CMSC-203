package BobsCircus;

import static org.junit.Assert.*;
import org.junit.Test;

public class TicketingOfficeTestStudent {

    @Test
    public void testConstructorInitialValues() {
        // 1. Setup: Create a TicketingOffice object with clear initial values
        TicketingOffice testOffice = new TicketingOffice("Red", 24.5, 12.0, "images/tickets.png");

        // 2. Variables: Read initial values using getter methods
        String actualColor = testOffice.getColor();
        double actualLength = testOffice.getLength();
        double actualWidth = testOffice.getWidth();
        String actualType = testOffice.getBuildingType();
        String actualPath = testOffice.getImagePath();
        String actualString = testOffice.toString();

        // 3. Verifications: Assert initial constructor states match (using delta 0.01 for doubles)
        assertEquals("Red", actualColor);
        assertEquals(24.5, actualLength, 0.01);
        assertEquals(12.0, actualWidth, 0.01);
        assertEquals("Ticketing Office", actualType);
        assertEquals("images/tickets.png", actualPath);
        
        // Check that toString operates and returns valid text data
        assertNotNull(actualString);
    }

    @Test
    public void testAllSetterModifications() {
        // 1. Setup: Create a default TicketingOffice object
        TicketingOffice testOffice = new TicketingOffice("White", 10.0, 10.0, "images/test.png");

        // 2. Action: Execute setter methods back-to-back
        testOffice.setColor("Yellow");
        testOffice.setBuildingType("Front Gate Office");
        testOffice.setSize(30.0, 15.5);

        // 3. Variables: Collect the newly altered field data
        String updatedColor = testOffice.getColor();
        String updatedType = testOffice.getBuildingType();
        double updatedLength = testOffice.getLength();
        double updatedWidth = testOffice.getWidth();

        // 4. Verifications: Confirm modifications updated the internal variables correctly
        assertEquals("Yellow", updatedColor);
        assertEquals("Front Gate Office", updatedType);
        assertEquals(30.0, updatedLength, 0.01);
        assertEquals(15.5, updatedWidth, 0.01);
    }
}
