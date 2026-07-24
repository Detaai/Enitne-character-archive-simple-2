import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    /**
     * Saves a list of characters to a text file.
     */
    public void saveToFile(String fileName, List<EntineCharacter> characters) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));

        for (EntineCharacter character : characters) {
            String type = character.getTypeLabel();
            String extra = character.getExtraInfo();
            String line = encode(type) + "|"
                    + encode(character.getName()) + "|"
                    + encode(character.getRace()) + "|"
                    + character.getAge() + "|"
                    + encode(character.getRole()) + "|"
                    + encode(character.getDescription()) + "|"
                    + encode(extra);
            writer.write(line);
            writer.newLine();
        }

        writer.close();
    }

    /**
     * Loads characters from a text file and returns them as a list.
     */
    public List<EntineCharacter> loadFromFile(String fileName) throws IOException {
        List<EntineCharacter> loadedCharacters = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = splitLine(line);
            if (parts.length < 7) {
                continue;
            }

            String type = decode(parts[0]);
            String name = decode(parts[1]);
            String race = decode(parts[2]);
            int age = Integer.parseInt(parts[3]);
            String role = decode(parts[4]);
            String description = decode(parts[5]);
            String extra = decode(parts[6]);

            EntineCharacter character;
            if (type.equalsIgnoreCase("Hero")) {
                String skill = extra.replace("Special Skill: ", "");
                character = new HeroCharacter(name, race, age, role, description, skill);
            } else if (type.equalsIgnoreCase("Villain")) {
                String plan = extra.replace("Evil Plan: ", "");
                character = new VillainCharacter(name, race, age, role, description, plan);
            } else {
                character = new EntineCharacter(name, race, age, role, description);
            }

            loadedCharacters.add(character);
        }

        reader.close();
        return loadedCharacters;
    }

    /**
     * Escapes control characters so one record stays on one line.
     */
    private String encode(String text) {
        return text.replace("\\", "\\\\").replace("|", "\\p").replace("\n", "\\n");
    }

    /**
     * Restores text that was escaped while saving.
     */
    private String decode(String text) {
        return text.replace("\\n", "\n").replace("\\p", "|").replace("\\\\", "\\");
    }

    /**
     * Splits a saved line by unescaped separators.
     */
    private String[] splitLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean escape = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (escape) {
                current.append('\\').append(c);
                escape = false;
            } else if (c == '\\') {
                escape = true;
            } else if (c == '|') {
                result.add(current.toString());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }

        result.add(current.toString());
        return result.toArray(new String[0]);
    }
}
