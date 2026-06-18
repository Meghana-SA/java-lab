class EmployeeInfo {
    int id;
    String name;
    double salary;

    EmployeeInfo() {
        this(101, "Meghana", 25000);
    }

    EmployeeInfo(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeChainDemo {
    public static void main(String[] args) {
        EmployeeInfo e = new EmployeeInfo();
        e.display();
    }
}