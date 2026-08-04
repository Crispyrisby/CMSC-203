package BobsCircus;
import java.util.Objects;
public class Lion implements Animal {
    private String name;
    private int age;
    private String species;
    private String color;
    private String imagePath;

    public Lion(String name, int age, String species, String color, String imagePath) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
        this.imagePath = imagePath;
    }

    @Override
    public void move() {
        System.out.println(name + " paces around the cage.");
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " roars.");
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
        Lion l = (Lion) obj;
        return age == l.age &&
                Objects.equals(name, l.name) &&
                Objects.equals(species, l.species) &&
                Objects.equals(color, l.color) &&
                Objects.equals(imagePath, l.imagePath);
    }
    
    @Override
    public String toString() {
        return String.format("Lion's [Name: %s, Age: %d, Species: %s, Color: %s]", name, age, species, color);
    }
}

