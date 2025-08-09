
    
 import java.io.*;
import java.util.Scanner;

public class NotesManager {
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Text-Based Notes Manager ---");
            System.out.println("1. Write New Note (Overwrite)");
            System.out.println("2. Append Note");
            System.out.println("3. View Notes");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    writeNote(false, sc);
                    break;
                case 2:
                    writeNote(true, sc);
                    break;
                case 3:
                    readNotes();
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }

    // Method to write or append a note
    private static void writeNote(boolean append, Scanner sc) {
        try (FileWriter fw = new FileWriter(FILE_NAME, append)) {
            System.out.println("Enter your note (type 'END' on a new line to finish):");
            StringBuilder note = new StringBuilder();
            String line;
            while (true) {
                line = sc.nextLine();
                if (line.equalsIgnoreCase("END")) break;
                note.append(line).append(System.lineSeparator());
            }
            fw.write(note.toString());
            System.out.println("Note saved successfully.");
        } catch (IOException e) {
            System.out.println("Error writing note: " + e.getMessage());
        }
    }

    // Method to read notes from file
    private static void readNotes() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n--- Your Notes ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("--- End of Notes ---");
        } catch (FileNotFoundException e) {
            System.out.println("No notes found. Start by writing one!");
        } catch (IOException e) {
            System.out.println("Error reading notes: " + e.getMessage());
        }
    }
}
