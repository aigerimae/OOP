package university;

public class Course {
    private String courseName;
    private int credits;

    // Constructor
    public Course(String courseName, int credits) {
        this.courseName = courseName;
        this.credits = credits;
    }

    // Getters and Setters
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    // Method
    public void displayCourse() {
        System.out.println("Course: " + courseName + ", Credits: " + credits);
    }
}
