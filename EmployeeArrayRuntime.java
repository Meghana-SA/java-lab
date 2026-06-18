class StaffMember {
    void work() {
        System.out.println("Staff Working");
    }
}

class DeveloperStaff extends StaffMember {
    void work() {
        System.out.println("Developer writes code");
    }
}

class TesterStaff extends StaffMember {
    void work() {
        System.out.println("Tester checks software");
    }
}

class ManagerStaff extends StaffMember {
    void work() {
        System.out.println("Manager manages team");
    }
}

public class EmployeeArrayRuntime {
    public static void main(String[] args) {

        StaffMember employees[] = {
            new DeveloperStaff(),
            new TesterStaff(),
            new ManagerStaff()
        };

        for (StaffMember e : employees) {
            e.work();
        }
    }
}