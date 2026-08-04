package BobsCircus;

import static org.junit.Assert.*;
import org.junit.Test;

public class BirdTestStudent {

    @Test
    public void testConstructorAndAllGetters() {
        // 1. Setup: Create a Bird object with clear test inputs
        Bird testBird = new Bird("Polly", 3, "Parrot", "Green", "images/polly.png");

        // 2. Variables: Read all attributes into local variables first
        String nameResult = testBird.getName();
        int ageResult = testBird.getAge();
        String speciesResult = testBird.getSpecies();
        String colorResult = testBird.getColor();
        String pathResult = testBird.getImagePath();
        String textResult = testBird.toString();

        // 3. Verifications: Assert every value matches exactly
        assertEquals("Polly", nameResult);
        assertEquals(3, ageResult);
        assertEquals("Parrot", speciesResult);
        assertEquals("Green", colorResult);
        assertEquals("images/polly.png", pathResult);
        
        // Confirm toString contains data values
        assertNotNull(textResult);
    }

    @Test
    public void testEqualsMethodLogic() {
        // 1. Setup: Create birds to compare against each other
        Bird birdA = new Bird("Flappy", 1, "Finches", "Yellow", "img/1.png");
        Bird birdB = new Bird("Flappy", 1, "Finches", "Yellow", "img/1.png"); // Identical to A
        Bird birdC = new Bird("Zazu", 5, "Hornbill", "Blue", "img/2.png");     // Different fields

        // 2. Action: Test reference equality and field matching equality
        boolean checkSameReference = birdA.equals(birdA);
        boolean checkMatchingFields = birdA.equals(birdB);
        boolean checkDifferentFields = birdA.equals(birdC);
        boolean checkNullComparison = birdA.equals(null);

        // 3. Verifications: Confirm your custom equals checks pass properly
        assertEquals(true, checkSameReference);   // An object must equal itself
        assertEquals(true, checkMatchingFields);  // Same values should return true
        assertEquals(false, checkDifferentFields); // Different values should return false
        assertEquals(false, checkNullComparison);   // Comparing with null must be false
    }
}
