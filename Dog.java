package petadoption;

public class Dog extends Animal {
    private String breed;
    private boolean trained;

    public Dog (String id, String name, int age, double adoptionFee, boolean vaccinated, String breed, boolean trained){
        super(id, name, age, adoptionFee, vaccinated);
        setBreed(breed);
        this.trained = trained;
    }

    public String getBreed(){
        return breed;
    }

    public void setBreed(String breed){
        if (breed == null || breed.trim().isEmpty()) this.breed = "Mixed";
        else this.breed = breed.trim();
    }

    public boolean isTrained() {
        return trained;
    }
    public void setTrained(boolean trained) {
        this.trained = trained;
    }

    @Override
    public String makeSound(){
        return "Woof!";
    }

    @Override
    public String getDetails(){
        return String.format("%s - Dog, Breed: %s, Trained: %s",
                super.getDetails(), getBreed(), isTrained() ? "Yes" : "No");
    }
}
