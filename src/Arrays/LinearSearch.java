package Arrays;
import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the size Array");
        int n=sc.nextInt();
        int[] arr =new int[n];

        System.out.println("enter the elements");
        for (int i=0;i<n;i++){
             arr[i]=sc.nextInt();
        }
        System.out.println("enter the element to be searched");
        int x=sc.nextInt();

        for(int i=0;i<n;i++){
            if (arr[i]==x){
                System.out.println("element found ");
            }
        }
    }
}
