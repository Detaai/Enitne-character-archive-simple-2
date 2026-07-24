import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private final CharacterManager manager;
    private final FileManager fileManager;
    private final Scanner scanner;

    /**
     * Creates the menu and receives manager objects it will use.
     */
    public Menu(CharacterManager manager, FileManager fileManager) {
        this.manager = manager;
        this.fileManager = fileManager;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Runs the menu loop until the user chooses Exit.
     */
    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readMenuChoice();

            switch (choice) {
                case 1:
                    viewAllCharacters();
                    break;
                case 2:
                    addCharacter();
                    break;
                case 3:
                    editCharacter();
                    break;
                case 4:
                    deleteCharacter();
                    break;
                case 5:
                    searchByName();
                    break;
                case 6:
                    searchByRace();
                    break;
                case 7:
                    searchByRole();
                    break;
                case 8:
                    sortAlphabetically();
                    break;
                case 9:
                    saveCharacters();
                    break;
                case 10:
                    loadCharacters();
                    break;
                case 11:
                    running = false;
                    System.out.println("\nGoodbye from the Entine Character Archive!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    /**
     * Prints the main menu choices.
     */
    private void printMenu() {
        System.out.println("\n=== Entine Character Archive ===");
        System.out.println("1. View all characters");
        System.out.println("2. Add character");
        System.out.println("3. Edit character");
        System.out.println("4. Delete character");
        System.out.println("5. Search by name");
        System.out.println("6. Search by race");
        System.out.println("7. Search by role");
        System.out.println("8. Sort alphabetically");
        System.out.println("9. Save characters to a file");
        System.out.println("10. Load characters from a file");
        System.out.println("11. Exit");
    }

    /**
     * Reads and validates the numeric menu choice.
     */
    private int readMenuChoice() {
        while (true) {
            System.out.print("Choose an option: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 11) {
                    return choice;
                }
                System.out.println("Please enter a number from 1 to 11.");
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    /**
     * Shows all characters with detail lines.
     */
    private void viewAllCharacters() {
        List<EntineCharacter> characters = manager.getAllCharacters();

        if (characters.isEmpty()) {
            System.out.println("\nArchive is empty.");
            return;
        }

        System.out.println("\n--- All Characters ---");
        for (int i = 0; i < characters.size(); i++) {
            EntineCharacter c = characters.get(i);
            System.out.println((i + 1) + ". " + c.getSummary() + " [Type: " + c.getTypeLabel() + "]");
            System.out.println("   Age: " + c.getAge());
            System.out.println("   Description: " + c.getDescription());
            if (!c.getExtraInfo().isEmpty()) {
                System.out.println("   " + c.getExtraInfo());
            }
        }
    }

    /**
     * Builds a new character by asking the user for all fields.
     */
    private void addCharacter() {
        System.out.println("\n--- Add Character ---");
        EntineCharacter character = createCharacterFromInput();
        manager.addCharacter(character);
        System.out.println("Character added successfully.");
    }

    /**
     * Lets the user replace a character at a selected index.
     */
    private void editCharacter() {
        List<EntineCharacter> characters = manager.getAllCharacters();

        if (characters.isEmpty()) {
            System.out.println("\nNo characters to edit.");
            return;
        }

        viewAllCharacters();
        int index = readIndex("Enter number of character to edit: ", characters.size());
        EntineCharacter updated = createCharacterFromInput();

        if (manager.editCharacter(index, updated)) {
            System.out.println("Character updated.");
        } else {
            System.out.println("Could not update character.");
        }
    }

    /**
     * Deletes one selected character from the list.
     */
    private void deleteCharacter() {
        List<EntineCharacter> characters = manager.getAllCharacters();

        if (characters.isEmpty()) {
            System.out.println("\nNo characters to delete.");
            return;
        }

        viewAllCharacters();
        int index = readIndex("Enter number of character to delete: ", characters.size());

        if (manager.deleteCharacter(index)) {
            System.out.println("Character deleted.");
        } else {
            System.out.println("Could not delete character.");
        }
    }

    /**
     * Searches and prints matches by name.
     */
    private void searchByName() {
        String keyword = readNonEmptyLine("Enter name keyword: ");
        printSearchResults(manager.searchByName(keyword));
    }

    /**
     * Searches and prints matches by race.
     */
    private void searchByRace() {
        String keyword = readNonEmptyLine("Enter race keyword: ");
        printSearchResults(manager.searchByRace(keyword));
    }

    /**
     * Searches and prints matches by role.
     */
    private void searchByRole() {
        String keyword = readNonEmptyLine("Enter role keyword: ");
        printSearchResults(manager.searchByRole(keyword));
    }

    /**
     * Sorts archive by name and confirms to user.
     */
    private void sortAlphabetically() {
        manager.sortAlphabetically();
        System.out.println("Characters sorted by name.");
    }

    /**
     * Saves all characters to a file path entered by user.
     */
    private void saveCharacters() {
        String fileName = readNonEmptyLine("Enter filename to save (example: characters.txt): ");

        try {
            fileManager.saveToFile(fileName, manager.getAllCharacters());
            System.out.println("Characters saved to " + fileName);
        } catch (IOException ex) {
            System.out.println("Save failed: " + ex.getMessage());
        }
    }

    /**
     * Loads characters from file and replaces current list.
     */
    private void loadCharacters() {
        String fileName = readNonEmptyLine("Enter filename to load: ");

        try {
            List<EntineCharacter> loaded = fileManager.loadFromFile(fileName);
            manager.replaceAll(loaded);
            System.out.println("Loaded " + loaded.size() + " characters from " + fileName);
        } catch (IOException ex) {
            System.out.println("Load failed: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            System.out.println("Load failed because file format is invalid.");
        }
    }

    /**
     * Shared helper to print any search result list.
     */
    private void printSearchResults(List<EntineCharacter> results) {
        if (results.isEmpty()) {
            System.out.println("No matching characters found.");
            return;
        }

        System.out.println("\nFound " + results.size() + " match(es):");
        for (EntineCharacter character : results) {
            System.out.println("- " + character.getSummary() + " [" + character.getTypeLabel() + "]");
        }
    }

    /**
     * Creates base, hero, or villain characters depending on user choice.
     */
    private EntineCharacter createCharacterFromInput() {
        String name = readNonEmptyLine("Name: ");
        String race = readNonEmptyLine("Race: ");
        int age = readPositiveInt("Age: ");
        String role = readNonEmptyLine("Role: ");
        String description = readNonEmptyLine("Description: ");

        int typeChoice = readTypeChoice();
        if (typeChoice == 2) {
            String skill = readNonEmptyLine("Hero special skill: ");
            return new HeroCharacter(name, race, age, role, description, skill);
        }
        if (typeChoice == 3) {
            String plan = readNonEmptyLine("Villain evil plan: ");
            return new VillainCharacter(name, race, age, role, description, plan);
        }
        return new EntineCharacter(name, race, age, role, description);
    }

    /**
     * Reads character type choice and validates range.
     */
    private int readTypeChoice() {
        while (true) {
            System.out.println("Select character type:");
            System.out.println("1. Base character");
            System.out.println("2. Hero character");
            System.out.println("3. Villain character");
            System.out.print("Type: ");

            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 3) {
                    return choice;
                }
                System.out.println("Please choose 1, 2, or 3.");
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    /**
     * Reads a required text value.
     */
    private String readNonEmptyLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    /**
     * Reads a positive integer value.
     */
    private int readPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
                System.out.println("Please enter a positive number.");
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    /**
     * Reads a 1-based index and converts it to 0-based.
     */
    private int readIndex(String prompt, int size) {
        while (true) {
            int choice = readPositiveInt(prompt);
            int index = choice - 1;
            if (index >= 0 && index < size) {
                return index;
            }
            System.out.println("Please choose a valid character number.");
        }
    }
}
