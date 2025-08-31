package petadoption;

//Special Needs Pet subclass
public class SpecialNeedsPet extends Animal {
    private String condition;
    private boolean medicationRequired;

    public SpecialNeedsPet(String id, String name, int age, double adoptionFee, boolean vaccinated, String condition, boolean medicationRequired) {
        super(id, name, age, adoptionFee, vaccinated);
        setCondition(condition);
        this.medicationRequired = medicationRequired;
    }

    public String getCondition() { return condition; }
    public void setCondition(String condition) {
        if (condition == null || condition.trim().isEmpty()) this.condition = "General care needs";
        else this.condition = condition.trim();
    }

    public boolean isMedicationRequired() { return medicationRequired; }
    public void setMedicationRequired(boolean medicationRequired) { this.medicationRequired = medicationRequired; }

    @Override
    public String makeSound() {
        return "— (quiet/fragile)";
    }

    @Override
    public String getDetails() {
        // fixed format string: use %s not &s, and close parentheses properly
        return String.format("%s - Special Needs: %s (Medication required: %s)",
                super.getDetails(), getCondition(), isMedicationRequired() ? "Yes" : "No");
    }
}
