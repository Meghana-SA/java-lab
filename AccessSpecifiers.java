//LAB - 05
class Parent {
    public int x = 10;
    protected int y = 20;
    private final int z = 30;
    public int getZ() {
        return z;
    }
}
public class AccessSpecifiers extends Parent {
    public static void main(String[] args) {
        AccessSpecifiers obj = new AccessSpecifiers();
        System.out.println(obj.x);
        System.out.println(obj.y);
        System.out.println(obj.getZ());
        // System.out.println(obj.z); // Compilation error: z has private access in Parent
    }
}