# 📝 Java Notes App

### 📁 Task 4: Java File I/O – Notes App
**Internship Track:** Java Developer Internship  
**Objective:** Build a text-based notes manager with persistent storage using File I/O.

---

## 🚀 Overview

This is a simple **Java-based Notes Application** that allows users to:
- Add new notes
- View all existing notes
- Edit existing notes
- Exit the application

All notes are **stored as individual `.txt` files** using Java's `FileWriter` and `FileReader` classes. Each note is saved inside a folder named `notes`, allowing persistent access even after the program is restarted.

---

## 🎯 Features

### ✅ 1. Add a New Note
- Prompts the user to enter a **title** and **content**.
- Saves the note as a `.txt` file using the title as the filename.
- Automatically sanitizes the title to avoid invalid characters.
- Example: A note titled `My First Note!` will be saved as `my_first_note.txt`.

### ✅ 2. View All Notes
- Lists all `.txt` files in the `notes` directory.
- Displays the title (converted back from filename) and full content of each note.
- Gracefully handles cases where no notes exist.

### ✅ 3. Edit a Note
- Lists all existing notes with indexes.
- Allows the user to select a note to edit by number.
- Displays current content and replaces it with new input.
- Entire note content is overwritten with the updated version.

### ✅ 4. Exit
- Exits the application cleanly with a goodbye message.

---

## 🧰 Tools & Technologies

- **Java 8+**
- **VS Code / IntelliJ / Any Java IDE**
- **Terminal / Command Prompt**

---

## 🛠️ How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/java-notes-app.git
   cd java-notes-app
2. Compile and run:
   ```bash
    javac Main.java
    java Main
   