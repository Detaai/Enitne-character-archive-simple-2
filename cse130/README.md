# Entine Character Archive

A Java console application for creating and managing characters from the fantasy world of Entine.

## Features
- View all archived characters
- Add new characters
- Edit existing characters
- Delete characters
- Search by name
- Search by race
- Search by role
- Sort characters alphabetically
- Save characters to a file
- Load characters from a file

## Concepts Demonstrated
- Classes and objects
- Encapsulation with private fields and getters/setters
- Inheritance (`HeroCharacter`, `VillainCharacter` extend `EntineCharacter`)
- Interface implementation (`ArchiveItem`)
- `ArrayList` collection management
- Input validation with `Scanner`
- File I/O with `BufferedReader` and `BufferedWriter`
- Menu-driven interaction and responsibility separation across classes

## Project Structure
- `src/EntineCharacterArchive.java` - Main entry point
- `src/EntineCharacter.java` - Base character model class
- `src/HeroCharacter.java` - Hero subclass
- `src/VillainCharacter.java` - Villain subclass
- `src/ArchiveItem.java` - Interface for archive items
- `src/CharacterManager.java` - Character list and search/sort logic
- `src/FileManager.java` - File save/load logic
- `src/Menu.java` - Console menu and user input flow

## Run Instructions (Windows CMD)

Compile:
```bat
cd /d c:\Users\caveg\OneDrive\Desktop\cse130
javac src\*.java
```

Run:
```bat
java -cp src EntineCharacterArchive
```
