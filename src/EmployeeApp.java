class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    void displayDetails() {
        System.out.println("Employee: " + name);
    }
}

class Teacher extends Employee {
    Teacher(String name) {
        super(name);
    }

    @Override
    void displayDetails() {
        System.out.println("Teacher: " + name);
    }
}

class AdminStaff extends Employee {
    AdminStaff(String name) {
        super(name);
    }

    @Override
    void displayDetails() {
        System.out.println("Admin Staff: " + name);
    }
}

public class EmployeeApp {
    public static void main(String[] args) {
        Employee t = new Teacher("Sita");
        Employee a = new AdminStaff("Hari");

        t.displayDetails();
        a.displayDetails();
    }
}