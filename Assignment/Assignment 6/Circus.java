package BobsCircus;
import java.util.ArrayList;
import java.util.List;

/**
 * The Circus class manages lists of animals, persons, and buildings. It
 * provides basic aggregation methods, sorting algorithms, and searches.
 * Developed for CMSC I.
 */
public class Circus {
	// Private instance fields to ensure proper encapsulation
	private final List<Animal> animals;
	private final List<Person> persons;
	private final List<Building> buildings;
	
	public Circus() {
		this.animals = new ArrayList<>();
		this.persons = new ArrayList<>();
		this.buildings = new ArrayList<>();
	}

//Management Methods

	public void addBuilding(Building building) {
		if (building != null) {
			this.buildings.add(building);
		}
	}

	public void displayAllBuildings() {
		for (Building building : this.buildings) {
			System.out.println(building.toString());
		}
	}

	public List<Building> getBuildings() {
		return this.buildings;
	}

	public void addPerson(Person person) {
		if (person != null) {
			this.persons.add(person);
		}
	}

	public void displayAllPersons() {
		for (Person person : this.persons) {
			System.out.println(person.toString());
		}
	}

	public List<Person> getPersons() {
		return this.persons;
	}

	public void addAnimal(Animal animal) {
		if (animal != null) {
			this.animals.add(animal);
		}
	}

	public void displayAllAnimals() {
		for (Animal animal : this.animals) {
			System.out.println(animal.toString());
		}
	}


	public List<Animal> getAnimals() {
		return this.animals;
	}


	public void sortAnimalsByAge() {
		int totalAnimals = this.animals.size();

		for (int i = 0; i < totalAnimals - 1; i++) {
			int minIndex = i;

			for (int j = i + 1; j < totalAnimals; j++) {
				if (this.animals.get(j).getAge() < this.animals.get(minIndex).getAge()) {
					minIndex = j;
				}
			}

			// Swap if a smaller age was found
			if (minIndex != i) {
				Animal temp = this.animals.get(i);
				this.animals.set(i, this.animals.get(minIndex));
				this.animals.set(minIndex, temp);
			}
		}
	}


	public void sortAnimalsByName() {
		int totalAnimals = this.animals.size();

		for (int i = 0; i < totalAnimals - 1; i++) {
			int minIndex = i;

			for (int j = i + 1; j < totalAnimals; j++) {
				String currentName = this.animals.get(j).getName();
				String minName = this.animals.get(minIndex).getName();

				if (currentName.compareToIgnoreCase(minName) < 0) {
					minIndex = j;
				}
			}

			// Swap if a smaller alphabetical name was found
			if (minIndex != i) {
				Animal temp = this.animals.get(i);
				this.animals.set(i, this.animals.get(minIndex));
				this.animals.set(minIndex, temp);
			}
		}
	}

	public String searchAnimalByName(String name) {
		if (name == null || name.trim().isEmpty()) {
			return "Invalid search criteria.";
		}

		for (Animal animal : this.animals) {
			if (animal.getName().equalsIgnoreCase(name.trim())) {
				return "Animal found: " + animal.toString();
			}
		}
		return "Animal not found.";
	}
}
