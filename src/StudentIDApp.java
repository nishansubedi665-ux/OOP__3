class StudentID {
    static int counter = 1000;
    int id;
    String name;

    StudentID(String name) {
        this.name = name;
        this.id = ++counter;
    }

    void display() {
        System.out.println(id + " - " + name);
    }
}

public class StudentIDApp {
    public static void main(String[] args) {
        StudentID s1 = new StudentID("Ram");
        StudentID s2 = new StudentID("Sita");

        s1.display();
        s2.display();
    }
}