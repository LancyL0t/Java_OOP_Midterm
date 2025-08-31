package petadoption;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class AdoptionProcess {
    private final PetShelter shelter;
    private final Scanner scanner;

    public AdoptionProcess(PetShelter shelter) {
        this.shelter = shelter;
        this.scanner = new Scanner(System.in);
    }

    // Main interactive loop
    public void runInteractive() {
        System.out.println("=== Welcome to " + shelter.getShelterName() + " ===");
        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": browsePets(); break;
                case "2": startAdoption(); break;
                case "3": joinWaitlistFlow(); break;
                case "4": shelter.viewWaitlist(); break;
                case "5": System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Display the main menu
    private void showMenu() {
        System.out.println("\nMenu:");
        System.out.println("1) Browse pets");
        System.out.println("2) Start adoption");
        System.out.println("3) Join waitlist");
        System.out.println("4) View waitlist");
        System.out.println("5) Exit");
        System.out.print("Choose: ");
    }

    // Browse available pets
    private void browsePets() {
        List<Animal> pets = shelter.listAvailablePets();
        if (pets.isEmpty()) {
            System.out.println("No pets are currently available.");
            return;
        }
        System.out.println("\nAvailable Pets:");
        for (Animal a : pets) {
            System.out.printf("[%s] %s - %s%n", a.getId(), a.getName(), a.getDetails());
        }
    }

    // Start the adoption process
    private void startAdoption() {
        if (shelter.isEmpty()) {
            System.out.println("All pets have been adopted.");
            return;
        }

        browsePets();  // Show available pets

        // Get user input for adopting multiple pets by ID
        System.out.println("Enter pet IDs to adopt (comma-separated): ");
        String input = scanner.nextLine().trim();
        String[] petIds = input.split("\\s*,\\s*");  // Handle spaces around commas

        // List to store adopted pets and records
        List<Animal> petsToAdopt = new ArrayList<>();
        double totalAdoptionFee = 0.0;

        // Get adopter details (only once)
        Adopter adopter = getAdopterDetails();

        // Loop through the IDs and process adoption for each pet
        for (String id : petIds) {
            id = id.trim();  // Remove any extra spaces
            Animal pet = shelter.findPetById(id);

            // Validate if pet ID exists
            if (pet == null) {
                System.out.println("Invalid pet ID: " + id + ". Pet not found or not available.");
                continue;
            }

            // Pre-Adoption Screening for this specific pet
            System.out.println("\n-- Pre-Adoption Screening for " + pet.getName() + " --");
            System.out.print("Do you have a safe home for this pet? (Yes/No): ");
            String home = scanner.nextLine().trim();
            System.out.print("Can you commit to medical needs (if any)? (Yes/No): ");
            String med = scanner.nextLine().trim();
            if (!home.equalsIgnoreCase("Yes") || !med.equalsIgnoreCase("Yes")) {
                System.out.println("Screening failed for " + pet.getName() + ". Adoption cannot proceed.");
                continue;
            }

            // Add pet to the adoption list and calculate total fee
            petsToAdopt.add(pet);
            totalAdoptionFee += pet.getAdoptionFee();  // Accumulate adoption fees
        }

        // Confirm adoption for all selected pets
        if (!petsToAdopt.isEmpty()) {
            System.out.printf("\nTotal adoption fee for %d pets: ₱%.2f. Confirm adoption for all pets? (Yes/No): ", petsToAdopt.size(), totalAdoptionFee);
            String confirm = scanner.nextLine().trim();

            // Validate confirmation
            if (!confirm.equalsIgnoreCase("Yes")) {
                System.out.println("Adoption cancelled.");
                return;
            }

            // Process adoption for all pets
            List<AdoptionRecord> adoptionRecords = new ArrayList<>();
            for (Animal pet : petsToAdopt) {
                AdoptionRecord record = shelter.adoptPet(adopter, pet);
                if (record != null) {
                    adoptionRecords.add(record);
                    System.out.println("\nThank you for adopting " + pet.getName() + "!");
                }
            }

            // Print all adoption records
            if (!adoptionRecords.isEmpty()) {
                System.out.println("\n===== All Adoption Records =====");
                for (AdoptionRecord record : adoptionRecords) {
                    record.printRecord(true);  // Print detailed record for each pet
                }
            } else {
                System.out.println("No pets were adopted.");
            }
        } else {
            System.out.println("No pets selected for adoption.");
        }
    }

    // Handle joining the waitlist
    private void joinWaitlistFlow() {
        Adopter adopter = getAdopterDetails();
        shelter.joinWaitlist(adopter);  // Add adopter to the waitlist
        System.out.println("You have been added to the waitlist.");
    }

    // Helper method for getting adopter details
    private Adopter getAdopterDetails() {
        System.out.println("\n-- Adopter Registration --");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Contact: ");
        String contact = scanner.nextLine().trim();
        System.out.print("Address: ");
        String address = scanner.nextLine().trim();
        return new Adopter(name, contact, address);
    }
}
