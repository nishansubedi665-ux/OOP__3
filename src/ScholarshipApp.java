abstract class Scholarship {
    abstract double getScholarship();
}

class MeritScholarship extends Scholarship {
    double getScholarship() {
        return 50000;
    }
}

class NeedBasedScholarship extends Scholarship {
    double getScholarship() {
        return 70000;
    }
}

public class ScholarshipApp {
    public static void main(String[] args) {
        Scholarship m = new MeritScholarship();
        Scholarship n = new NeedBasedScholarship();

        System.out.println("Merit: " + m.getScholarship());
        System.out.println("Need: " + n.getScholarship());
    }
}