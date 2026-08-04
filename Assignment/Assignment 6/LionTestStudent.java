package BobsCircus;

import static org.junit.Assert.*;
import org.junit.Test;

public class LionTestStudent {

    @Test
    public void testConstructorAndAllGetters() {
        // 1. Setup: Create a Lion object with specific test data
        Lion testLion = new Lion("Simba", 4, "African Lion", "Gold", "images/simba.png");

        // 2. Variables: Read all attribute fields into simple local variables
        String nameResult = testLion.getName();
        int ageResult = testLion.getAge();
        String speciesResult = testLion.getSpecies();
        String colorResult = testLion.getColor();
        String pathResult = testLion.getImagePath();
        String textResult = testLion.toString();

        // 3. Verifications: Assert every value matches constructor input exactly
        assertEquals("Simba", nameResult);
        assertEquals(4, ageResult);
        assertEquals("African Lion", speciesResult);
        assertEquals("Gold", colorResult);
        assertEquals("images/simba.png", pathResult);
        
        // Confirm toString text structure generation is not null
        assertNotNull(textResult);
    }

    @Test
    public void testEqualsMethodLogic() {
        // 1. Setup: Create lion objects with matching or mismatching inputs
        Lion lion1 = new Lion("Mufasa", 8, "Cat", "Tan", "img/mufasa.png");
        Lion lion2 = new Lion("Mufasa", 8, "Cat", "Tan", "img/mufasa.png"); // Identical values
        Lion lion3 = new Lion("Scar", 7, "Cat", "Dark Brown", "img/scar.png"); // Different values

        // 2. Action: Test the logical equality code conditions
        boolean checkSameReference = lion1.equals(lion1);
        boolean checkMatchingFields = lion1.equals(lion2);
        boolean checkDifferentFields = lion1.equals(lion3);
        boolean checkNullComparison = lion1.equals(null);

        // 3. Verifications: Verify true or false outputs match your logic branches
        assertEquals(true, checkSameReference);
        assertEquals(true, checkMatchingFields);
        assertEquals(false, checkDifferentFields);
        assertEquals(false, checkNullComparison);
    }
}
