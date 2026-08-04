package BobsCircus;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class AcrobaticTestStudent {

    private Acrobatic acrobat1;
    private Acrobatic acrobat2;

    @Before
    public void setUp() {
        // Initialize objects with clear data to test your constructor fields
        acrobat1 = new Acrobatic("John Doe", 28, 5, "Trapeze Artist", "images/john.png");
        acrobat2 = new Acrobatic("Jane Smith", 34, 12, "Tightrope Walker", "images/jane.png");
    }

    @Test
    public void testGetJob() {
        // Explicitly tests that the job field matches what went into the constructor
        String expectedJob = "Trapeze Artist";
        String actualJob = acrobat1.getJob();
        assertEquals(expectedJob, actualJob);
    }

    @Test
    public void testGetImagePath() {
        // Explicitly tests that the image path field matches what went into the constructor
        String expectedPath = "images/john.png";
        String actualPath = acrobat1.getImagePath();
        assertEquals(expectedPath, actualPath);
    }

    @Test
    public void testInheritedGetters() {
        // Verifies your super() constructor call accurately passed values up to the Person class
        assertEquals("John Doe", acrobat1.getName());
        assertEquals(28, acrobat1.getAge());
        assertEquals(5, acrobat1.getYearsWorked());
    }

    @Test
    public void testToString() {
        String result = acrobat1.toString();
        
        // Simple verification that your overriden toString structured the output text properly
        assertNotNull(result);
        
        // Verifies the method correctly prepended your custom class label
        boolean startsCorrectly = result.startsWith("Acrobatic - ");
        assertEquals(true, startsCorrectly);
    }
}
