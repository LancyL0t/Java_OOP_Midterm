package petadoption;

public abstract class Animal{
    private final String id;
    private String name;
    private int age;
    private double adoptionFee;
    private boolean vaccinated;

    public Animal(String id, String name, int age, double adoptionFee, boolean vaccinated){
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("id Required");
        this.id = id;
        setName(name);
        setAge(age);
        setAdoptionFee(adoptionFee);
        this.vaccinated = vaccinated;
    }

    public String getId() {
        return id;}

    public String getName() {
        return name;
    }

    public void setName(String name){
        if (name == null || name.trim().isEmpty()) this.name = "Unknown";
        else this.name = name.trim();
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age) {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative.");
        this.age = age;
    }

    public double getAdoptionFee() {
        return adoptionFee;
    }

    public void setAdoptionFee(double fee) {
        if (fee < 0) throw new IllegalArgumentException("Adoption fee cannot be negative");
        this.adoptionFee = fee; // assigning the fee to the field
    }

    public boolean isVaccinated() {
        return vaccinated;
    }

    public void setVaccinated(boolean vaccinated) {
        this.vaccinated = vaccinated;
    }

    public abstract String makeSound();

    public String getDetails(){
        return String.format("%s (%d yrs) - Fee: ₱%.2f - Vaccinated: %s",
                getName(), getAge(), getAdoptionFee(), isVaccinated() ? "Yes" : "No");
    }

    @Override
    public String toString(){
        return String.format("[%s] %s", getId(), getDetails());
    }
}