package university;

public class Main {
    public static void main(String[] args) {

        Course course1 = new Course("Object Oriented Programming", 5);
        Course course2 = new Course("Introduction to programming 1", 5);

        Professor professor1 = new Professor("Orazova Arailym", "SE");
        Professor professor2 = new Professor("Nurlankyzy Aislu", "SE");

        University university = new University("Astana IT University", "Astana");

        course1.displayCourse();
        course2.displayCourse();

        professor1.displayProfessor();
        professor2.displayProfessor();

        university.displayUniversity();


        System.out.println("Are courses equal? " +
                course1.getCourseName().equals(course2.getCourseName()));
    }
}
