import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Grade & GPA Tracker ===");
        System.out.print("Enter student full name: ");
        String name = scanner.nextLine().trim();

        Student student = new Student(name);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = getValidInt(scanner, "Choose an option (1-4): ");

            switch (choice) {
                case 1:
                    addCourseFlow(scanner, student);
                    break;
                case 2:
                    viewTranscript(student);
                    break;
                case 3:
                    exportTranscript(student);
                    break;
                case 4:
                    System.out.println("Exiting tracker. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-4.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add a Course");
        System.out.println("2. View Courses & Current GPA");
        System.out.println("3. Save Transcript to File");
        System.out.println("4. Exit");
    }

    private static void addCourseFlow(Scanner scanner, Student student) {
        System.out.print("Enter course code (e.g., CSCI-1301): ");
        String code = scanner.nextLine().trim();

        System.out.print("Enter course name (e.g., Programming Principles I): ");
        String title = scanner.nextLine().trim();

        int credits = getValidInt(scanner, "Enter credit hours (1-4): ");
        double grade = getValidDouble(scanner, "Enter numeric grade (0-100): ");

        Course newCourse = new Course(code, title, credits, grade);
        student.addCourse(newCourse);
        System.out.println("Added: " + newCourse.getCourseCode() + " (" + newCourse.getLetterGrade() + ")");
    }

    private static void viewTranscript(Student student) {
        System.out.println("\n--- Transcript for " + student.getStudentName() + " ---");
        if (student.getCourses().isEmpty()) {
            System.out.println("No courses added yet.");
            return;
        }
        for (Course c : student.getCourses()) {
            System.out.println(c);
        }
        System.out.printf("Current GPA: %.2f%n", student.calculateGPA());
    }

    private static void exportTranscript(Student student) {
        try {
            student.saveTranscriptToFile("transcript.txt");
            System.out.println("Success! Saved to transcript.txt");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private static int getValidInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }

    private static double getValidDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = scanner.nextDouble();
                scanner.nextLine();
                if (val >= 0 && val <= 100) {
                    return val;
                }
                System.out.println("Please enter a grade between 0 and 100.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }
}
