import java.util.ArrayList;
import java.util.Scanner;
public class IntegerListManager{
public static void main(String[] args){
ArrayList<Integer> list=new ArrayList<Integer>();
Scanner sc=new Scanner(System.in);
System.out.println("Enter 10 elements:");
for(int i=0;i<10;i++){
list.add(sc.nextInt());
}
for(int i=0;i<list.size();i++){
for(int j=i+1;j<list.size();j++){
if(list.get(i).equals(list.get(j))){
list.remove(j);
j--;
}
}
}
System.out.println("Final list:");
System.out.println(list);
sc.close();
}
}