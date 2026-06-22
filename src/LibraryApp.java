class Member {
    String name;

    Member(String name) {
        this.name = name;
    }

    int borrowingLimit() {
        return 2;
    }
}

class StudentMember extends Member {
    StudentMember(String name) {
        super(name);
    }

    int borrowingLimit() {
        return 5;
    }
}

class TeacherMember extends Member {
    TeacherMember(String name) {
        super(name);
    }

    int borrowingLimit() {
        return 10;
    }
}

public class LibraryApp {
    public static void main(String[] args) {
        Member s = new StudentMember("Ram");
        Member t = new TeacherMember("Sita");

        System.out.println("Student limit: " + s.borrowingLimit());
        System.out.println("Teacher limit: " + t.borrowingLimit());
    }
}