import Course_Package.Course;
import sudent_package.student;

public class Main {
    public static void main(String[] args) {
        Course c1 = new Course("Object oriented programming", "Bit123");
        c1.courseResults();
        student s1 = new student("Peace", 25, "BSSE1");
        s1.displayResults();

    }
}
