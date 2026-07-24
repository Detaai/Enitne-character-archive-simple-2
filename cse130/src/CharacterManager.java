import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CharacterManager {
    private final ArrayList<EntineCharacter> characters;

    /**
     * Creates a manager with an empty character list.
     */
    public CharacterManager() {
        this.characters = new ArrayList<>();
    }

    /**
     * Adds one character to the archive.
     */
    public void addCharacter(EntineCharacter character) {
        characters.add(character);
    }

    /**
     * Returns all characters currently in the archive.
     */
    public List<EntineCharacter> getAllCharacters() {
        return characters;
    }

    /**
     * Replaces a character at a specific index.
     */
    public boolean editCharacter(int index, EntineCharacter updatedCharacter) {
        if (index < 0 || index >= characters.size()) {
            return false;
        }
        characters.set(index, updatedCharacter);
        return true;
    }

    /**
     * Deletes a character at a specific index.
     */
    public boolean deleteCharacter(int index) {
        if (index < 0 || index >= characters.size()) {
            return false;
        }
        characters.remove(index);
        return true;
    }

    /**
     * Searches characters by matching name text.
     */
    public List<EntineCharacter> searchByName(String keyword) {
        return searchByField(keyword, "name");
    }

    /**
     * Searches characters by matching race text.
     */
    public List<EntineCharacter> searchByRace(String keyword) {
        return searchByField(keyword, "race");
    }

    /**
     * Searches characters by matching role text.
     */
    public List<EntineCharacter> searchByRole(String keyword) {
        return searchByField(keyword, "role");
    }

    /**
     * Sorts the list alphabetically by name.
     */
    public void sortAlphabetically() {
        Collections.sort(characters, Comparator.comparing(EntineCharacter::getName, String.CASE_INSENSITIVE_ORDER));
    }

    /**
     * Clears and replaces all characters from a new list.
     */
    public void replaceAll(List<EntineCharacter> loadedCharacters) {
        characters.clear();
        characters.addAll(loadedCharacters);
    }

    /**
     * Adds a few sample records so the archive has starter data.
     */
    public void seedSampleData() {
        characters.clear();
        characters.add(new HeroCharacter("Randeth", "Human", 21, "Swordsman", "A determined adventurer and defender of his team.", "Blade Rush"));
        characters.add(new HeroCharacter("Gwen", "Half-Elf", 22, "Swordswoman", "A fighter who relies on precision and discipline.", "Counter Stance"));
        characters.add(new EntineCharacter("Rinn", "Dark Elf", 200, "Bard", "A traveling musician with deep knowledge of history."));
        characters.add(new VillainCharacter("Bluma", "Demon", 130, "Duelist", "A mysterious demon with a dangerous past.", "Break the alliance of nearby kingdoms"));
        characters.add(new VillainCharacter("Morvak", "Orc", 47, "War Chief", "A tactical leader who commands a large raiding force.", "Take over the mountain trade routes"));
    }

    /**
     * Shared helper used by all text-based searches.
     */
    private List<EntineCharacter> searchByField(String keyword, String field) {
        List<EntineCharacter> matches = new ArrayList<>();
        String text = keyword.toLowerCase();

        for (EntineCharacter character : characters) {
            String value;
            if (field.equals("name")) {
                value = character.getName();
            } else if (field.equals("race")) {
                value = character.getRace();
            } else {
                value = character.getRole();
            }

            if (value.toLowerCase().contains(text)) {
                matches.add(character);
            }
        }

        return matches;
    }
}
