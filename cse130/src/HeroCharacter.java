public class HeroCharacter extends EntineCharacter {
    private String specialSkill;

    /**
     * Creates a hero character with an additional special skill field.
     */
    public HeroCharacter(String name, String race, int age, String role, String description, String specialSkill) {
        super(name, race, age, role, description);
        this.specialSkill = specialSkill;
    }

    /**
     * Returns the hero's special skill.
     */
    public String getSpecialSkill() {
        return specialSkill;
    }

    /**
     * Updates the hero's special skill.
     */
    public void setSpecialSkill(String specialSkill) {
        this.specialSkill = specialSkill;
    }

    @Override
    public String getTypeLabel() {
        return "Hero";
    }

    @Override
    public String getExtraInfo() {
        return "Special Skill: " + specialSkill;
    }
}
