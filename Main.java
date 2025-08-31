package petadoption;

public class Main {
    public static void main(String[] args) {
        PetShelter shelter = new PetShelter("Popol and Kupa Adoption Center");

        // Create new pet objects
        Animal dog1 = new Dog("D-12", "Chewie", 2, 5000.0, true, "Shih Tzu", true);
        Animal cat1 = new Cat("C-21", "Oliver", 1, 2000.0, true, "Orange", true);
        Animal special1 = new SpecialNeedsPet("S-31", "Coco", 4, 70000, true, "Blind", true);
        Animal dog2 = new Dog("D-2", "Rex", 3, 1200.0, true, "Golden Retriever", false);
        Animal cat2 = new Cat("C-20", "Whiskers", 2, 800.0, true, "Black", true);
        Animal special2 = new SpecialNeedsPet("S-32", "Bella", 5, 5000.0, false, "Deaf", true);

        // Add pets to the shelter
        shelter.addPet(dog1);
        shelter.addPet(cat1);
        shelter.addPet(special1);
        shelter.addPet(dog2);
        shelter.addPet(cat2);
        shelter.addPet(special2);

        // Start Interactive Adoption Session
        System.out.println("\n=== Now launching Interactive adoption flow ===");
        AdoptionProcess process = new AdoptionProcess(shelter);
        process.runInteractive();

        // Exit program
        System.out.println("Application terminated");
    }
}
