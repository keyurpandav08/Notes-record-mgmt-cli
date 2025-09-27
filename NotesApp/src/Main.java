import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isClose = false;
        System.out.println("Welcome to My Notes App");

        while (!isClose) {
            System.out.println("\nChoose Option From Below");
            System.out.println("1. Add a New Note");
            System.out.println("2. View All Notes");
            System.out.println("3. Edit a Note");
            System.out.println("4. Exit");

            int input = sc.nextInt();
            sc.nextLine(); // Consume the rest of the line

            switch (input) {
                case 1:
                    System.out.println("Enter your note Title:");
                    String title = sc.nextLine();
                    System.out.println("Enter Content:");
                    String content = sc.nextLine();
                    addNote(title, content);
                    break;
                case 2:
                    showNotes();
                    break;
                case 3:
                    edit();
                    break;
                case 4:
                    isClose = true;
                    System.out.println("Exiting Notes App. Goodbye!");
                    break;
                default:
                    System.out.println("Enter a Valid Number (1-4)");
                    break;
            }
        }

        sc.close();
    }

    private static void addNote(String title, String content) {
        String filename = title.toLowerCase().replace(" ", "_").replaceAll("[^a-z0-9_]", "") + ".txt";

        File notesFolder = new File("notes");
        if (!notesFolder.exists()) {
            notesFolder.mkdir();
        }

        File noteFile = new File(notesFolder, filename);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(noteFile))) {
            writer.write(content);
            writer.newLine();
            System.out.println("Note added successfully as " + filename);
        } catch (IOException e) {
            System.err.println("An error occurred while adding the note: " + e.getMessage());
        }
    }

    private static void showNotes() {
        File notesFolder = new File("notes");
        if (!notesFolder.exists() || notesFolder.listFiles() == null) {
            System.out.println("No notes found.");
            return;
        }

        File[] files = notesFolder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files.length == 0) {
            System.out.println("No notes found.");
            return;
        }

        System.out.println("\n--- Your Notes ---");
        for (File file : files) {
            System.out.println("Title: " + file.getName().replace(".txt", "").replace("_", " "));
            System.out.println("Content:");
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                System.err.println("Error reading note " + file.getName());
            }
            System.out.println("------------------");
        }
    }

    private static void edit() {
        File folder = new File("notes");
        File[] noteFiles = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (noteFiles == null || noteFiles.length == 0) {
            System.out.println("No notes to edit.");
            return;
        }

        System.out.println("\nChoose a note to edit:");
        for (int i = 0; i < noteFiles.length; i++) {
            String noteTitle = noteFiles[i].getName().replace(".txt", "").replace("_", " ");
            System.out.println((i + 1) + ". " + noteTitle);
        }

        Scanner sc = new Scanner(System.in);
        int editChoice;

        try {
            editChoice = sc.nextInt();
            sc.nextLine(); // consume newline
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a number.");
            sc.nextLine(); // clear the invalid input
            return;
        }

        if (editChoice < 1 || editChoice > noteFiles.length) {
            System.out.println("Invalid choice.");
            return;
        }

        File noteToEdit = noteFiles[editChoice - 1];

        System.out.println("Current Content:");
        try (BufferedReader reader = new BufferedReader(new FileReader(noteToEdit))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading existing content: " + e.getMessage());
        }

        System.out.println("\nEnter new content (it will replace the old one):");
        String newContent = sc.nextLine();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(noteToEdit))) {
            writer.write(newContent);
            System.out.println("Note updated successfully.");
        } catch (IOException e) {
            System.err.println("Error updating the note: " + e.getMessage());
        }
    }

}
