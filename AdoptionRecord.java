package petadoption;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class AdoptionRecord {
    public enum Status { PENDING, COMPLETED, CANCELLED }

    private final String recordId;
    private final Adopter adopter;
    private final Animal pet;
    private final LocalDateTime createdAt;
    private Status status;
    private final String note;

    public AdoptionRecord(Adopter adopter, Animal pet, String note) {
        this.recordId = "R-" + UUID.randomUUID().toString().substring(0, 8); // Create unique record ID
        this.adopter = adopter;
        this.pet = pet;
        this.createdAt = LocalDateTime.now();
        this.status = Status.PENDING; // Default status is PENDING
        this.note = (note == null) ? "" : note;
    }

    public String getRecordId() { return recordId; }
    public Adopter getAdopter() { return adopter; }
    public Animal getPet() { return pet; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    // Print the adoption record, with detailed information
    public void printRecord(boolean detailed) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        System.out.println("\n\n\n===== ADOPTION RECORD =====");
        System.out.println("Record ID: " + recordId);
        System.out.println("Adopter: " + adopter.getAdopterDetails());
        System.out.println("Pet: " + pet.getId() + " - " + pet.getName());
        System.out.printf("Fee: ₱%.2f%n", pet.getAdoptionFee());
        System.out.println("Status: " + status);
        System.out.println("Created: " + createdAt.format(fmt));
        if (!note.isEmpty()) System.out.println("Note: " + note);
        if (detailed) {
            // Print pet details
            String details = pet.getDetails();
            System.out.println("Pet details: " + details);
        }
        System.out.println("===========================");
    }
}
