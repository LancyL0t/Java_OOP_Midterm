package petadoption;

import java.util.ArrayList;
import java.util.List;

public class PetShelter {
    private final String shelterName;
    private final List<Animal> availablePets = new ArrayList<>();  // List of pets available for adoption
    private final Waitlist waitlist = new Waitlist();  // Waitlist for adopters

    // Constructor
    public PetShelter(String shelterName) {
        this.shelterName = shelterName == null ? "Shelter" : shelterName;
    }

    // Method to add a new pet to the shelter
    public void addPet(Animal pet) {
        if (pet == null) return;

        // Add the pet to the available list
        availablePets.add(pet);

        // Check if there is anyone on the waitlist
        if (!waitlist.isEmpty()) {
            // Get the first adopter from the waitlist
            Adopter adopter = waitlist.poll();
            if (adopter != null) {
                // Assign the pet to the adopter
                System.out.println("Now, a new pet has been added. Assigning " + pet.getName() + " to the first adopter in the waitlist:");
                System.out.println("Adopter: " + adopter.getName());
                System.out.println("Pet: " + pet.getName());
                adoptPet(adopter, pet);  // Assign the pet to the adopter
            }
        }
    }

    // Method to list available pets for adoption
    public List<Animal> listAvailablePets() {
        return new ArrayList<>(availablePets);  // Return a copy of available pets list
    }

    // Method to join the waitlist
    public void joinWaitlist(Adopter adopter) {
        waitlist.join(adopter);  // Add adopter to the waitlist
    }

    // Method to view the current waitlist
    public void viewWaitlist() {
        System.out.println("Current waitlist:");
        if (waitlist.isEmpty()) {
            System.out.println("The waitlist is empty. Consider adopting a pet or waiting for one to become available.");
        } else {
            int position = 1;
            for (Adopter adopter : waitlist.getQueue()) {
                System.out.println("Position " + position + ": " + adopter.getName() + ", Contact: " + adopter.getContactNumber());
                position++;
            }
        }
    }


    // Method to find a pet by its ID
    public Animal findPetById(String id) {
        for (Animal pet : availablePets) {
            if (pet.getId().equals(id)) {
                return pet;  // Return the pet if the ID matches
            }
        }
        return null;  // Return null if no pet matches the ID
    }

    // Method to adopt a pet
    public AdoptionRecord adoptPet(Adopter adopter, Animal pet) {
        if (adopter == null || pet == null) {
            System.out.println("Adopter or Pet is null.");
            return null;
        }

        if (!availablePets.contains(pet)) {
            System.out.println("Pet " + pet.getName() + " is not available for adoption.");
            return null;
        }

        // Move pet from availablePets to adoptedPets
        availablePets.remove(pet);

        // Create an adoption record
        AdoptionRecord record = new AdoptionRecord(adopter, pet, "Adopted via shelter");
        return record;
    }

    // Method to check if the shelter has any available pets
    public boolean isEmpty() {
        return availablePets.isEmpty();  // Check if there are no pets available for adoption
    }

    // Getter for shelter name
    public String getShelterName() {
        return shelterName;
    }
}
