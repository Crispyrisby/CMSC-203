package BobsCircus;
import java.util.Objects;
public class Bird implements Animal {
    private String name;
    private int age;
    private String species;
    private String color;
    private String imagePath;

    public Bird(String name, int age, String species, String color, String imagePath) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
        this.imagePath = imagePath;
    }

    @Override
    //move()
    public void move() {
        System.out.println(name + " the " + species + " flaps around the circus.");
    }

    @Override
    //makeSound()
    public void makeSound() {
        System.out.println(name + " chirps.");
    }

    @Override
    //getName()
    public String getName() {
        return name;
    }

    @Override
    //getAge()
    public int getAge() {
        return age;
    }

    @Override
    //getSpecies()
    public String getSpecies() {
        return species;
    }

    @Override
    //getColor()
    public String getColor() {
        return color;
    }

    @Override
    //getImagePath()
    public String getImagePath() {
        return imagePath;
    }

    @Override
    //equals()
    public boolean equals(Object obj) {
        // Check for reference equality
        if (this == obj) return true; 

        // Check for null or different class
        if (obj == null || getClass() != obj.getClass()) return false; 

        // Compare fields for logical equality
        Bird otherB = (Bird) obj;
        return age == otherB.age && 
               Objects.equals(name, otherB.name) && 
               Objects.equals(species, otherB.species) && 
               Objects.equals(color, otherB.color) &&
               Objects.equals(imagePath, otherB.imagePath);
    }
	
    @Override
    public String toString() {
        return String.format("Bird [Name: %s, Age: %d, Species: %s, Color: %s]", name, age, species, color);
    }
}
