package petadoption;

public class Cat extends Animal {
    private String color;
    public boolean indoor;

    public Cat(String id, String name, int age, double adoptionFee, boolean vaccinated, String color, boolean indoor){
        super(id, name, age, adoptionFee, vaccinated);
        setColor(color);
        this.indoor = indoor;
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        if (color == null || color.trim().isEmpty()) this.color = "Unknown";
        else this.color = color.trim();
    }

    public boolean isIndoor() {
        return indoor;
    }

    public void setIndoor(boolean indoor){
        this.indoor = indoor;
    }

    @Override
    public String makeSound(){
        return "Meow!";
    }

    @Override
    public String getDetails(){
        return String.format("%s - Cat, Color: %s, Indoor: %s",
                super.getDetails(), getColor(), isIndoor() ? "Yes" : "No");
    }
}
