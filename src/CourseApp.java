import java.util.*;

class Course {
    String name;

    Course(String name) {
        this.name = name;
    }
}

class StudentCourse {
    String name;
    List<Course> courses = new ArrayList<>();

    StudentCourse(String name) {
        this.name = name;
    }

    void addCourse(Course c) {
        courses.add(c);
    }

    void displayCourses() {
        System.out.println("Student: " + name);
        System.out.println("Courses:");
        for (Course c : courses) {
            System.out.println("- " + c.name);
        }
    }
}

public class CourseApp {
    public static void main(String[] args) {
        StudentCourse s = new StudentCourse("Nishan");

        s.addCourse(new Course("Java"));
        s.addCourse(new Course("DBMS"));
        s.addCourse(new Course("Networking"));

        s.displayCourses();
    }
}