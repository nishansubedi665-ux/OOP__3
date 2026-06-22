
class Student {
    private String name;
    private int roll;
    private String faculty;

    public Student(String name, int roll, String faculty) {
        this.name = name;
        this.roll = roll;
        this.faculty = faculty;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getRoll() { return roll; }
    public void setRoll(int roll) { this.roll = roll; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public void displayProfile() {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Faculty: " + faculty);
    }
}

public class StudentProfileApp {
    public static void main(String[] args) {
        Student s = new Student("Ram", 101, "BCA");
        s.displayProfile();
    }
}
