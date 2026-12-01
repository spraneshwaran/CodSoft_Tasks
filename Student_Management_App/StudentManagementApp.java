import java.io.*;
import java.util.*;

public class StudentManagementApp {
    private static final String DATA_FILE = "students.csv";
    private Map<String, Student> students = new LinkedHashMap<>();
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManagementApp app = new StudentManagementApp();
        app.loadFromFile();
        app.run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            showMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    addStudentFlow();
                    break;
                case "2":
                    editStudentFlow();
                    break;
                case "3":
                    searchStudentFlow();
                    break;
                case "4":
                    listAll();
                    break;
                case "5":
                    removeStudentFlow();
                    break;
                case "6":
                    saveToFile();
                    System.out.println("Saved. Exiting.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\nStudent Management System");
        System.out.println("1. Add new student");
        System.out.println("2. Edit student");
        System.out.println("3. Search student");
        System.out.println("4. Display all students");
        System.out.println("5. Delete student");
        System.out.println("6. Save & Exit");
        System.out.print("Choose option: ");
    }

    private void addStudentFlow() {
        System.out.print("Enter roll number: ");
        String roll = sc.nextLine().trim();
        if (roll.isEmpty()) {
            System.out.println("Roll number required.");
            return;
        }
        if (students.containsKey(roll)) {
            System.out.println("Roll number already exists.");
            return;
        }
        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name required.");
            return;
        }
        System.out.print("Enter grade (number or letter): ");
        String grade = sc.nextLine().trim();
        Student s = new Student(roll, name, grade);
        students.put(roll, s);
        System.out.println("Student added successfully.");
    }

    private void editStudentFlow() {
        System.out.print("Enter roll number to edit: ");
        String roll = sc.nextLine().trim();
        Student s = students.get(roll);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter new name (leave blank to keep): ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) s.setName(name);
        System.out.print("Enter new grade (leave blank to keep): ");
        String grade = sc.nextLine().trim();
        if (!grade.isEmpty()) s.setGrade(grade);
        System.out.println("Student updated.");
    }

    private void searchStudentFlow() {
        System.out.print("Enter search term (roll or name): ");
        String term = sc.nextLine().trim().toLowerCase();
        List<Student> found = new ArrayList<>();
        for (Student s : students.values()) {
            if (s.getRollNumber().toLowerCase().contains(term) ||
                s.getName().toLowerCase().contains(term)) {
                found.add(s);
            }
        }
        if (found.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("Found " + found.size() + " student(s):");
            found.forEach(System.out::println);
        }
    }

    private void listAll() {
        if (students.isEmpty()) {
            System.out.println("No students in system.");
            return;
        }
        System.out.println("Students:");
        students.values().forEach(System.out::println);
    }

    private void removeStudentFlow() {
        System.out.print("Enter roll number to delete: ");
        String roll = sc.nextLine().trim();
        Student removed = students.remove(roll);
        if (removed == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Student removed: " + removed.getName());
        }
    }

    // Persistence (CSV)
    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(DATA_FILE))) {
            // header: roll,name,grade
            for (Student s : students.values()) {
                pw.printf("%s,%s,%s%n",
                        escapeCsv(s.getRollNumber()),
                        escapeCsv(s.getName()),
                        escapeCsv(s.getGrade()));
            }
        } catch (IOException e) {
            System.err.println("Failed to save data: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File f = new File(DATA_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = splitCsv(line);
                if (parts.length >= 3) {
                    Student s = new Student(parts[0], parts[1], parts[2]);
                    students.put(parts[0], s);
                }
            }
        } catch (IOException e) {
            System.err.println("Failed to load data: " + e.getMessage());
        }
    }

    // simple CSV helpers (no external lib)
    private String escapeCsv(String v) {
        if (v == null) return "";
        if (v.contains(",") || v.contains("\"") || v.contains("\n")) {
            v = v.replace("\"", "\"\"");
            return "\"" + v + "\"";
        } else return v;
    }

    private String[] splitCsv(String line) {
        // Very simple CSV parser sufficient for our small data
        List<String> out = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    // check for escaped quote
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        cur.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    cur.append(c);
                }
            } else {
                if (c == '"') {
                    inQuotes = true;
                } else if (c == ',') {
                    out.add(cur.toString());
                    cur.setLength(0);
                } else {
                    cur.append(c);
                }
            }
        }
        out.add(cur.toString());
        return out.toArray(new String[0]);
    }

    // Student inner class
    static class Student {
        private String rollNumber;
        private String name;
        private String grade;

        public Student(String rollNumber, String name, String grade) {
            this.rollNumber = rollNumber;
            this.name = name;
            this.grade = grade;
        }

        public String getRollNumber() { return rollNumber; }
        public String getName() { return name; }
        public String getGrade() { return grade; }
        public void setName(String name) { this.name = name; }
        public void setGrade(String grade) { this.grade = grade; }

        @Override
        public String toString() {
            return String.format("Roll: %s | Name: %s | Grade: %s", rollNumber, name, grade);
        }
    }
}
