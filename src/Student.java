
public class Student {
    private String id;
    private String name;
    private int[] grades;

    //Constructor
    public Student(String id, String name, int[] grades) {
        this.id = id;
        this.name = name;
        this.grades = grades;

    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int[] getGrades() {
        return grades;
    }
// Calculate average grade
    public double calculateAverage() {
        int sum = 0;
        for (int grade : grades) { //
            sum += grade;
        }
        double v = (double) sum / grades.length;
        return v;
    }

    // Display student details
    public void displayDetails() {
        System.out.printf("ID: %s | Name: %s | Avg: %.2f%n",
                id, name, calculateAverage());
    }

    }



