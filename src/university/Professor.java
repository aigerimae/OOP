package university;

public class Professor {
    private String name;
    private String department;

    // Constructor
    public Professor(String name, String department) {
        this.name = name;
        this.department = department;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Method
    public void displayProfessor() {
        System.out.println("Professor: " + name + ", Department: " + department);
    }
}
