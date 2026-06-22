interface ResultProcessor {
    double calculateGrade(int marks);
}

class EngineeringDepartment implements ResultProcessor {
    public double calculateGrade(int marks) {
        return marks / 10.0;
    }
}

class ManagementDepartment implements ResultProcessor {
    public double calculateGrade(int marks) {
        return (marks / 10.0) + 1;
    }
}

public class ResultApp {
    public static void main(String[] args) {
        ResultProcessor eng = new EngineeringDepartment();
        ResultProcessor mgmt = new ManagementDepartment();

        System.out.println("Eng Grade: " + eng.calculateGrade(85));
        System.out.println("Mgmt Grade: " + mgmt.calculateGrade(85));
    }
}
