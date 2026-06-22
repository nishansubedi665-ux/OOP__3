class Attendance {
    double calculateAttendance(double present, double total) {
        return (present / total) * 100;
    }
}

class EngineeringAttendance extends Attendance {
    double calculateAttendance(double present, double total) {
        return super.calculateAttendance(present, total) - 2;
    }
}

class MedicalAttendance extends Attendance {
    double calculateAttendance(double present, double total) {
        return super.calculateAttendance(present, total);
    }
}

public class AttendanceApp {
    public static void main(String[] args) {
        Attendance e = new EngineeringAttendance();
        Attendance m = new MedicalAttendance();

        System.out.println("Eng: " + e.calculateAttendance(45, 50));
        System.out.println("Med: " + m.calculateAttendance(45, 50));
    }
}