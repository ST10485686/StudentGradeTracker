public class HonorsStudent extends Student {
    private String honorAward; //


    // Constructor ( Calls the superclass constructor)
    public HonorsStudent(String id, String name, int[] grades, String honorAward) {
        super(id, name, grades);
        this.honorAward = this.honorAward;

    }

    // Override displayDetails() to include honorAward
    @Override
    public void displayDetails() {
        System.out.printf("ID: %s | Name: %s (Honors: %s) | Avg: %.2f%n",
                getId(), getName(), honorAward, calculateAverage());

    }
}


