// LAB 4_1
// Program using while loop to print even numbers (1–100) 
public class Evenwhile {

    public static void main(String[] args) {

        int i = 1;

        while (i <= 100) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
            i++;
        }

    }
}
