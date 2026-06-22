abstract class StudentFee {
    abstract double calculateFee();
}

class Undergraduate extends StudentFee {
    double calculateFee() {
        return 50000;
    }
}

class Graduate extends StudentFee {
    double calculateFee() {
        return 80000;
    }
}

public class FeeApp {
    public static void main(String[] args) {
        StudentFee u = new Undergraduate();
        StudentFee g = new Graduate();

        System.out.println("UG Fee: " + u.calculateFee());
        System.out.println("PG Fee: " + g.calculateFee());
    }
}