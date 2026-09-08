package com.campus.lab;

import java.util.Scanner;

public class CampusLabApp {
    private final Scanner scanner;
    private final StudentManager studentManager;
    private final Laboratory laboratory;

    public CampusLabApp() {
        scanner = new Scanner(System.in);
        studentManager = new StudentManager();
        laboratory = new Laboratory();
    }

    public static void main(String[] args) {
        CampusLabApp app = new CampusLabApp();
        app.run();
    }

    public void run() {
        boolean running = true;

        System.out.println("=================================================");
        System.out.println("          CAMPUS COMPUTER LAB SYSTEM");
        System.out.println("=================================================");

        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> registerStudent();
                    case "2" -> searchStudent();
                    case "3" -> updateStudent();
                    case "4" -> deleteStudent();
                    case "5" -> studentManager.displayStudents();
                    case "6" -> allocateComputer();
                    case "7" -> releaseComputer();
                    case "8" -> laboratory.displayLab(laboratory.getComputers());
                    case "9" -> displayReport();
                    case "10" -> sortStudents();
                    case "0" -> {
                        running = false;
                        System.out.println("Exiting the system. Goodbye.");
                    }
                    default -> System.out.println("Invalid menu choice. Please select a valid option.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid numeric input. Please enter a number.");
            } catch (Exception ex) {
                System.out.println("The operation could not be completed: " + ex.getMessage());
            }
        }

        scanner.close();
    }

    private void displayMenu() {
        System.out.println("\n==================== MAIN MENU ====================");
        System.out.println("1. Register Student");
        System.out.println("2. Search Student");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Display Students");
        System.out.println("6. Allocate Computer");
        System.out.println("7. Release Computer");
        System.out.println("8. Display Lab");
        System.out.println("9. Display Report");
        System.out.println("10. Sort Students");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private void registerStudent() {
        System.out.println("\n--- Register Student ---");

        System.out.print("Enter student number: ");
        String number = scanner.nextLine().trim();

        if (studentManager.searchStudent(number) != null) {
            System.out.println("Registration failed: student number already exists.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        System.out.println("Select student type:");
        System.out.println("1. Undergraduate");
        System.out.println("2. Postgraduate");
        System.out.println("3. Short Course");
        System.out.print("Enter type: ");

        int typeChoice = Integer.parseInt(scanner.nextLine().trim());
        StudentType type;

        switch (typeChoice) {
            case 1 -> type = StudentType.UNDERGRADUATE;
            case 2 -> type = StudentType.POSTGRADUATE;
            case 3 -> type = StudentType.SHORT_COURSE;
            default -> {
                System.out.println("Invalid student type.");
                return;
            }
        }

        Student student;

        if (type == StudentType.UNDERGRADUATE) {
            System.out.print("Enter course: ");
            String course = scanner.nextLine().trim();
            student = new UndergraduateStudent(number, name, type, course);
        } else {
            student = new Student(number, name, type);
        }

        if (studentManager.registerStudent(student)) {
            System.out.println("Student registered successfully.");
        } else {
            System.out.println("Student registration failed.");
        }
    }

    private void searchStudent() {
        System.out.println("\n--- Search Student ---");
        System.out.print("Enter student number: ");
        String number = scanner.nextLine().trim();

        Student student = studentManager.searchStudent(number);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Student found:");
            System.out.println(student);
        }
    }

    private void updateStudent() {
        System.out.println("\n--- Update Student ---");
        System.out.print("Enter student number to update: ");
        String number = scanner.nextLine().trim();

        Student student = studentManager.searchStudent(number);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current details:");
        System.out.println(student);

        System.out.print("Enter new name: ");
        String name = scanner.nextLine().trim();

        System.out.println("Select new student type:");
        System.out.println("1. Undergraduate");
        System.out.println("2. Postgraduate");
        System.out.println("3. Short Course");
        System.out.print("Enter type: ");
        int typeChoice = Integer.parseInt(scanner.nextLine().trim());

        StudentType type = switch (typeChoice) {
            case 1 -> StudentType.UNDERGRADUATE;
            case 2 -> StudentType.POSTGRADUATE;
            case 3 -> StudentType.SHORT_COURSE;
            default -> null;
        };

        if (type == null) {
            System.out.println("Invalid student type.");
            return;
        }

        if (type == StudentType.UNDERGRADUATE
                && !(student instanceof UndergraduateStudent)) {
            System.out.print("Enter course: ");
            String course = scanner.nextLine().trim();

            if (studentManager.replaceWithUndergraduate(number, name, course)) {
                System.out.println("Student updated successfully.");
            } else {
                System.out.println("Student update failed.");
            }
            return;
        }

        String course = null;
        if (student instanceof UndergraduateStudent) {
            System.out.print("Enter course: ");
            course = scanner.nextLine().trim();
        }

        if (studentManager.updateStudent(number, name, type, course)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Student update failed.");
        }
    }

    private void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        System.out.print("Enter student number to delete: ");
        String number = scanner.nextLine().trim();

        Student student = studentManager.searchStudent(number);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        if (student instanceof UndergraduateStudent undergraduate) {
            laboratory.releaseForStudent(undergraduate);
        }

        if (studentManager.deleteStudent(number)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student could not be deleted.");
        }
    }

    private void allocateComputer() {
        System.out.println("\n--- Allocate Computer ---");
        System.out.print("Enter undergraduate student number: ");
        String number = scanner.nextLine().trim();

        Student student = studentManager.searchStudent(number);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        if (!(student instanceof UndergraduateStudent undergraduate)) {
            System.out.println("Only UndergraduateStudent objects may be allocated computers.");
            return;
        }

        if (undergraduate.getComputerNumber() != null) {
            System.out.println("This student already has computer "
                    + undergraduate.getComputerNumber() + " allocated.");
            return;
        }

        System.out.print("Enter computer number (1-12): ");
        int computerNumber = Integer.parseInt(scanner.nextLine().trim());

        if (!laboratory.isValidComputerNumber(computerNumber)) {
            System.out.println("Invalid computer number. Please select a number from 1 to "
                    + laboratory.getTotalComputers() + ".");
            return;
        }

        if (!laboratory.isAvailable(computerNumber)) {
            System.out.println("Computer " + computerNumber + " is already occupied.");
            return;
        }

        if (laboratory.allocate(computerNumber, undergraduate)) {
            System.out.println("Computer " + computerNumber
                    + " allocated successfully to " + undergraduate.getStudentName() + ".");
        } else {
            System.out.println("Computer allocation failed.");
        }
    }

    private void releaseComputer() {
        System.out.println("\n--- Release Computer ---");
        System.out.print("Enter computer number (1-12): ");
        int computerNumber = Integer.parseInt(scanner.nextLine().trim());

        if (!laboratory.isValidComputerNumber(computerNumber)) {
            System.out.println("Invalid computer number.");
            return;
        }

        if (laboratory.isAvailable(computerNumber)) {
            System.out.println("Computer " + computerNumber + " is already available.");
            return;
        }

        int oldStudentComputer = computerNumber;
        if (laboratory.release(computerNumber)) {
            // Keep the student object consistent with the lab array.
            for (Student student : studentManager.getStudents()) {
                if (student instanceof UndergraduateStudent undergraduate
                        && undergraduate.getComputerNumber() != null
                        && undergraduate.getComputerNumber() == oldStudentComputer) {
                    undergraduate.setComputerNumber(null);
                    break;
                }
            }

            System.out.println("Computer " + computerNumber + " released successfully.");
        } else {
            System.out.println("Computer could not be released.");
        }
    }

    private void displayReport() {
        int total = laboratory.getTotalComputers();
        int occupied = laboratory.getOccupiedComputers();
        int available = laboratory.getAvailableComputers();
        double utilisation = laboratory.getUtilisationPercentage();

        System.out.println("\n================ UTILISATION REPORT ================");
        System.out.println("Total computers:    " + total);
        System.out.println("Occupied computers: " + occupied);
        System.out.println("Available computers:" + available);
        System.out.printf("Lab utilisation:    %.2f%%%n", utilisation);
        System.out.println("=====================================================");
    }

    private void sortStudents() {
        System.out.println("\n--- Sort Students ---");
        System.out.println("1. Sort by student number");
        System.out.println("2. Sort by student name");
        System.out.print("Enter option: ");

        int option = Integer.parseInt(scanner.nextLine().trim());

        switch (option) {
            case 1 -> {
                studentManager.sortByNumber();
                System.out.println("Students sorted by student number.");
                studentManager.displayStudents();
            }
            case 2 -> {
                studentManager.sortByName();
                System.out.println("Students sorted by student name.");
                studentManager.displayStudents();
            }
            default -> System.out.println("Invalid sorting option.");
        }
    }
}
