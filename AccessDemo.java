//LAB - 06
class Parent {
    private final int a = 10;
    protected int b = 20;
    public int c = 30;

    void showPrivate() {
        System.out.println("Private a: " + a);
    }
}
class Child extends Parent {
    void display() {
        showPrivate();
        System.out.println("Protected b: " + b);
        System.out.println("Public c: " + c);
    }
}
public class AccessDemo {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}
