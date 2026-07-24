public class VillainCharacter extends EntineCharacter {
    private String evilPlan;

    /**
     * Creates a villain character with an additional evil plan field.
     */
    public VillainCharacter(String name, String race, int age, String role, String description, String evilPlan) {
        super(name, race, age, role, description);
        this.evilPlan = evilPlan;
    }

    /**
     * Returns the villain's evil plan.
     */
    public String getEvilPlan() {
        return evilPlan;
    }

    /**
     * Updates the villain's evil plan.
     */
    public void setEvilPlan(String evilPlan) {
        this.evilPlan = evilPlan;
    }

    @Override
    public String getTypeLabel() {
        return "Villain";
    }

    @Override
    public String getExtraInfo() {
        return "Evil Plan: " + evilPlan;
    }
}
