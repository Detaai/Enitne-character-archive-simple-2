public class EntineCharacter implements ArchiveItem {
    private String name;
    private String race;
    private int age;
    private String role;
    private String description;

    /**
     * Creates a new character with basic identity information.
     */
    public EntineCharacter(String name, String race, int age, String role, String description) {
        this.name = name;
        this.race = race;
        this.age = age;
        this.role = role;
        this.description = description;
    }

    /**
     * Returns the character's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the character's race.
     */
    public String getRace() {
        return race;
    }

    /**
     * Returns the character's age.
     */
    public int getAge() {
        return age;
    }

    /**
     * Returns the character's role.
     */
    public String getRole() {
        return role;
    }

    /**
     * Returns the character's description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Updates the character's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Updates the character's race.
     */
    public void setRace(String race) {
        this.race = race;
    }

    /**
     * Updates the character's age.
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Updates the character's role.
     */
    public void setRole(String role) {
        this.role = role;
    }

    /**
     * Updates the character's description.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns a short summary used by lists in the archive.
     */
    @Override
    public String getSummary() {
        return name + " (" + race + ", " + role + ")";
    }

    /**
     * Returns the class label so users can see the character type.
     */
    public String getTypeLabel() {
        return "Base";
    }

    /**
     * Returns extra subclass-specific information, if any.
     */
    public String getExtraInfo() {
        return "";
    }

    @Override
    public String toString() {
        return getSummary();
    }
}
