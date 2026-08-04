package BobsCircus;

import static org.junit.Assert.*;
import org.junit.Test;

public class ClerkTestStudent {

    @Test
    public void testConstructorAndSpecificGetters() {
        // 1. Setup: Create a Clerk object with specific test data
        Clerk testClerk = new Clerk("Alice Smith", 30, 4, "Ticket Manager", "images/clerk1.png");

        // 2. Variables: Read specific local fields into simple variables
        String actualJob = testClerk.getJob();
        String actualPath = testClerk.getImagePath();

        // 3. Verifications: Check that the local constructor parameters match exactly
        assertEquals("Ticket Manager", actualJob);
        assertEquals("images/clerk1.png", actualPath);
    }

    @Test
    public void testInheritedPersonGetters() {
        // 1. Setup: Create a Clerk object with specific data values
        Clerk testClerk = new Clerk("Bob Jones", 45, 10, "Accountant", "images/clerk2.png");

        // 2. Variables: Gather the fields inherited from the Person class
        String actualName = testClerk.getName();
        int actualAge = testClerk.getAge();
        int actualYears = testClerk.getYearsWorked();

        // 3. Verifications: Confirm super() passed all fields up to the Person class correctly
        assertEquals("Bob Jones", actualName);
        assertEquals(45, actualAge);
        assertEquals(10, actualYears);
    }

    @Test
    public void testToStringFormatting() {
        // 1. Setup: Create a Clerk object
        Clerk testClerk = new Clerk("Charlie", 22, 1, "Front Desk", "images/clerk3.png");

        // 2. Action: Capture the toString text output
        String actualString = testClerk.toString();

        // 3. Verifications: Perform simple evaluations on the string contents
        assertNotNull(actualString);
        
        // Check that your custom class-specific prefix is prepended accurately
        boolean hasCorrectPrefix = actualString.startsWith("Clerk - ");
        assertEquals(true, hasCorrectPrefix);
    }
}
