import java.util.Scanner;
public class FrequencyArray{
public static void main(String[] args){
int[] arr=new int[5];
int[] visited=new int[5];
int count;
Scanner sc=new Scanner(System.in);
System.out.println("Enter 5 elements:");
for(int i=0;i<5;i++){
arr[i]=sc.nextInt();
visited[i]=0;
}
for(int i=0;i<5;i++){
if(visited[i]==1){
continue;
}
count=1;
for(int j=i+1;j<5;j++){
if(arr[i]==arr[j]){
count++;
visited[j]=1;
}
}
System.out.println(arr[i]+" occurs "+count+" times");
}
sc.close();
}
}