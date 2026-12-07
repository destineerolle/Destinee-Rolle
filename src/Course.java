public class Course {
    private String courseCode;
    private String courseName;
    private int creditHours;
    private double numericGrade;

    public Course(String courseCode, String courseName, int creditHours, double numericGrade) {
        this.courseCode = courseCode.toUpperCase();
        this.courseName = courseName;
        this.creditHours = creditHours;
        this.numericGrade = numericGrade;
    }

    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public int getCreditHours() { return creditHours; }
    public double getNumericGrade() { return numericGrade; }

    public void setNumericGrade(double numericGrade) {
        if (numericGrade >= 0 && numericGrade <= 100) {
            this.numericGrade = numericGrade;
        }
    }

    public char getLetterGrade() {
        if (numericGrade >= 90) return 'A';
        else if (numericGrade >= 80) return 'B';
        else if (numericGrade >= 70) return 'C';
        else if (numericGrade >= 60) return 'D';
        else return 'F';
    }

    public double getGradePoints() {
        switch (getLetterGrade()) {
            case 'A': return 4.0;
            case 'B': return 3.0;
            case 'C': return 2.0;
            case 'D': return 1.0;
            default:  return 0.0;
        }
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-22s | Credits: %d | Grade: %.1f (%c)",
                courseCode, courseName, creditHours, numericGrade, getLetterGrade());
    }
}

