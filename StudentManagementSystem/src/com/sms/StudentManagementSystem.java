package com.sms;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {

    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("=== Student Management System ===");
        while (true) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> add();
                case 2 -> list();
                case 3 -> update();
                case 4 -> delete();
                case 5 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1) Add Student");
        System.out.println("2) View All Students");
        System.out.println("3) Update Student");
        System.out.println("4) Delete Student");
        System.out.println("5) Exit");
    }

    private static void add() {
        String name = readNonEmpty("Name: ");
        int age = readPositiveInt("Age: ");
        String grade = readNonEmpty("Grade (e.g., A/B/C): ");
        int id = dao.addStudent(new Student(name, age, grade));
        if (id > 0) {
            System.out.println("Student added with ID: " + id);
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void list() {
        List<Student> all = dao.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\nID   | Name                 | Age | Grade");
        System.out.println("-----+----------------------+-----+-------");
        for (Student s : all) {
            System.out.println(s);
        }
    }

    private static void update() {
        int id = readPositiveInt("Enter ID to update: ");
        Student existing = dao.findById(id);
        if (existing == null) {
            System.out.println("No student found with ID " + id);
            return;
        }
        System.out.println("Current: " + existing);
        String name = readNonEmpty("New Name: ");
        int age = readPositiveInt("New Age: ");
        String grade = readNonEmpty("New Grade: ");
        boolean ok = dao.updateStudent(new Student(id, name, age, grade));
        System.out.println(ok ? "Updated." : "Update failed.");
    }

    private static void delete() {
        int id = readPositiveInt("Enter ID to delete: ");
        boolean ok = dao.deleteStudent(id);
        System.out.println(ok ? "Deleted." : "Delete failed (ID not found?).");
    }

    // ---- input helpers ----
    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.println("Value cannot be empty.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int v = readInt(prompt);
            if (v > 0) return v;
            System.out.println("Please enter a positive integer.");
        }
    }
}