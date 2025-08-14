import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeTrackerAppTest {
    @Test
    public void testStudentAverage() {
        int[] grades = {85, 90, 78};
        Student student = new Student("S001", "Sine", grades);
        assertEquals(84.33, student.calculateAverage(), 0.01);  // Delta for double precision
    }

    @Test
    public void testHonorsStudent() {
        int[] grades = {95, 98, 92};
        HonorsStudent honorsStudent = new HonorsStudent("S002", "Khaya", grades, "Science Award");
        assertEquals(95.0, honorsStudent.calculateAverage(), 0.01);
    }

    @Test
    public void testEmptyGrades() {
        int[] grades = {};
    }
}
