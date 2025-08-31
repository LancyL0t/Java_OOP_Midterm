package petadoption;

import java.util.LinkedList;
import java.util.Queue;

public class Waitlist {
    private final Queue<Adopter> queue = new LinkedList<>();  // The queue to hold adopters

    // Method to add an adopter to the waitlist
    public void join(Adopter adopter) {
        if (adopter == null) return;

        // Check if the adopter is already on the waitlist based on contact number
        for (Adopter existingAdopter : queue) {
            if (existingAdopter.getContactNumber().equals(adopter.getContactNumber())) {
                System.out.println(adopter.getName() + " is already on the waitlist.");
                return;  // Prevent adding the same adopter again
            }
        }

        queue.add(adopter);  // Add adopter to the waitlist
        System.out.println(adopter.getName() + " has been added to the waitlist.");
    }

    // Method to get the next adopter from the waitlist (first in line)
    public Adopter poll() {
        return queue.poll();  // Removes and returns the first adopter from the queue
    }

    // Method to check if the waitlist is empty
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // Method to return the entire queue of adopters
    public Queue<Adopter> getQueue() {
        return queue;
    }
}
