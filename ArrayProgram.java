// LAB 12 : 1st program 
import java.util.Scanner;
public class ArrayProgram {
    public static void main(String[] args) {
        int[] arr = new int[10];
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        // Input elements
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }
        // Assume first element is largest and smallest
        int largest = arr[0];
        int smallest = arr[0];
        // Find largest and smallest
        for (int i = 0; i < 10; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        // Display all elements
        System.out.println("Array Elements are:");

        for (int i = 0; i < 10; i++) {
            System.out.print(arr[i] + " ");
        }
        // Display results
        System.out.println("\nSum of elements = " + sum);
        System.out.println("Largest number = " + largest);
        System.out.println("Smallest number = " + smallest);
        sc.close();
    }
}