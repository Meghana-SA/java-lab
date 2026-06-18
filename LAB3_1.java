public class LAB3_1 {

    String name;
    int age;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println();
    }

    public static void main(String[] args) {

        LAB3_1 s1 = new LAB3_1();
        LAB3_1 s2 = new LAB3_1();
        LAB3_1 s3 = new LAB3_1();

        s1.name = "Michael";
        s1.age = 20;

        s2.name = "Will Byers";
        s2.age = 20;

        s3.name = "Steve Harrington";
        s3.age = 24;

        s1.display();
        s2.display();
        s3.display();
    }
}