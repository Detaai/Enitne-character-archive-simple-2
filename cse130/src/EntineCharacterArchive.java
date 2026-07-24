public class EntineCharacterArchive {
    /**
     * Program entry point. Sets up managers and starts the menu loop.
     */
    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();
        manager.seedSampleData();

        FileManager fileManager = new FileManager();
        Menu menu = new Menu(manager, fileManager);
        menu.start();
    }
}
