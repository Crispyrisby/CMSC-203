package BobsCircus;

public class Dog implements Animal {
    private String name;
    private int age;
    private String species;
    private String color;
    private String imagePath;

    public Dog(String name, int age, String species, String color, String imagePath) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
        this.imagePath = imagePath;
    }

    @Override
    public void makeSound() {
        System.out.println("Bark!");
    }

    @Override
    public void move() {
        System.out.println("Walks around.\n");
    }

    //Getters
    @Override
    public String getName() { 
        return this.name; 
    }

    @Override
    public int getAge() { 
        return this.age; 
    }

    @Override
    public String getSpecies() { 
        return this.species; 
    }

    @Override
    public String getColor() { 
        return this.color; 
    }

    @Override
    public String getImagePath() { 
        return this.imagePath; 
    }

    @Override
    public String toString() {
        return String.format("Dog [Name: %s, Age: %d, Species: %s, Color: %s]", 
                             this.name, this.age, this.species, this.color);
    }
}
