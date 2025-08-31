package petadoption;

public class Adopter {
    private String name;
    private String contactNumber;
    private String address;

    public Adopter(String name, String contactNumber, String address) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.address = address;
    }

    // Method to return adopter's details
    public String getAdopterDetails() {
        return "Name: " + name + ", Contact: " + contactNumber + ", Address: " + address;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getAddress() {
        return address;
    }
}
