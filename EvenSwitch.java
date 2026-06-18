// LAB 4_2
// Program using switch statement to print even numbers (1–100)
public class EvenSwitch {

    public static void main(String[] args) {

        for (int i = 1; i <= 100; i++) {

            switch (i % 2) {
                case 0:
                    System.out.println(i);
                    break;
                default:
                    break;
            }

        }
    }
}
//fibonnacci
//multiple