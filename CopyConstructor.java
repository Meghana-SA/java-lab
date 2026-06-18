// LAB - 5
public class CopyConstructor {
    int x;
    public CopyConstructor() {
        x = 10;
        System.out.println("Public constructor called. x = " + x);
    }
    private CopyConstructor(int a) {
        x = a;
        System.out.println("Private constructor called. x = " + x);
    }
    protected CopyConstructor(String s) {
        x = 20;
        System.out.println("Protected constructor called. Message: " + s);
    }
    public static void main(String[] args) {
        CopyConstructor c1 = new CopyConstructor();         // Calls public
        System.out.println("c1.x = " + c1.x);
        CopyConstructor c2 = new CopyConstructor(50);      // Calls private
        System.out.println("c2.x = " + c2.x);
        CopyConstructor c3 = new CopyConstructor("Hello"); // Calls protected
        System.out.println("c3.x = " + c3.x);
    }
}