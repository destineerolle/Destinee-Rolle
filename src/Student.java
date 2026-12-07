import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.IOException;

public class Student {
    private String studentName;
    private ArrayList<Course> courses;

    public Student(String studentName) {
        this.studentName = studentName;
        this.courses = new ArrayList<>();
    }

    public String getStudentName() { return studentName; }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public double calculateGPA() {
        if (courses.isEmpty()) return 0.0;

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (Course c : courses) {
            totalPoints += c.getGradePoints() * c.getCreditHours();
            totalCredits += c.getCreditHours();
        }

        double rawGPA = totalPoints / totalCredits;
        return Math.round(rawGPA * 100.0) / 100.0;
    }

    public void saveTranscriptToFile(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(filename)) {
            writer.println("=========================================");
            writer.println("OFFICIAL ACADEMIC SUMMARY: " + studentName.toUpperCase());
            writer.println("=========================================");
            for (Course c : courses) {
                writer.println(c.toString());
            }
            writer.println("-----------------------------------------");
            writer.printf("Cumulative GPA: %.2f%n", calculateGPA());
        }
    }
}
