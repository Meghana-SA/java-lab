import java.util.Scanner;
public class EvenNumberDisplay{
public static void main(String[] args){
int size;
Scanner sc=new Scanner(System.in);
System.out.println("Enter size of array:");
size=sc.nextInt();
int[] arr=new int[size];
System.out.println("Enter array elements:");
for(int i=0;i<size;i++){
arr[i]=sc.nextInt();
}
System.out.println("Even numbers are:");
for(int i=0;i<size;i++){
if(arr[i]%2==0){
System.out.print(arr[i]+" ");
}
}
sc.close();
}
}