public class Student {
    private final String id;
    private final String name;
    private final int[] grades;

    // Constructor
    public Student(String id, String name, int[] grades) {
        this.id = id;
        this.name = name;
        // Defensive copy so original array can’t be modified externally
        this.grades = grades.clone();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Return a copy to prevent outside modification
    public int[] getGrades() {
        return grades.clone();
    }

    // Calculate average grade
    public double calculateAverage() {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    // Display student details
    public void displayDetails() {
        System.out.printf("ID: %s | Name: %s | Avg: %.2f%n",
                id, name, calculateAverage());
    }
}





