import java.util.Scanner;

public class GradeTrackerApp {
    private static Student[] students = new Student[50];  // Array to store students
    private static int studentCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {  // Main loop
            System.out.println("\n=== Student Grade Tracker ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Class Average");
            System.out.println("4. Find Top Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayAllStudents(); break;
                case 3: calculateClassAverage(); break;
                case 4: findTopStudent(); break;
                case 5: running = false; break;
                default: System.out.println("Invalid option!");
            }
        }
        System.out.println("Exiting...");

    }

    // Method to add a new student (supports HonorsStudent)
    private static void addStudent() {
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter number of grades: ");
        int numGrades = scanner.nextInt();
        int[] grades = new int[numGrades];

        System.out.println("Enter grades:");
        for (int i = 0; i < numGrades; i++) {  // Loop to input grades
            System.out.printf("Grade %d: ", i + 1);
            grades[i] = scanner.nextInt();
        }

        System.out.print("Is this an honors student? (Y/N): ");
        char honorsChoice = scanner.next().charAt(0);

        if (honorsChoice == 'Y' || honorsChoice == 'y') {
            scanner.nextLine();  // Consume newline
            System.out.print("Enter honor award (e.g., 'Math Excellence'): ");
            String award = scanner.nextLine();
            students[studentCount++] = new HonorsStudent(id, name, grades, award);
        } else {
            students[studentCount++] = new Student(id, name, grades);
        }
        System.out.println("Student added successfully!");
    }

    // Display all students
    private static void displayAllStudents() {
        System.out.println("\n=== Student List ===");
        for (int i = 0; i < studentCount; i++) {
            students[i].displayDetails();
        }
    }

    // Calculate class average
    private static void calculateClassAverage() {
        if (studentCount == 0) {
            System.out.println("No students in the system!");
            return;
        }

        double total = 0;
        for (int i = 0; i < studentCount; i++) {  // Loop through students
            total += students[i].calculateAverage();
        }
        System.out.printf("Class Average: %.2f%n", total / studentCount);
    }

    // Find the student with the highest average
    private static void findTopStudent() {
        if (studentCount == 0) {
            System.out.println("No students in the system!");
            return;
        }

        Student topStudent = students[0];
        for (int i = 1; i < studentCount; i++) {  // Loop to find the student
            if (students[i].calculateAverage() > topStudent.calculateAverage()) {
                topStudent = students[i];
            }
        }

        System.out.println("\n=== Top Student ===");
        topStudent.displayDetails();


    }
}
