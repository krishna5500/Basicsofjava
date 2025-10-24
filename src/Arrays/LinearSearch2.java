package Arrays;
import java.util.Scanner;
public class LinearSearch2 {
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
        // solution using boolean

        boolean a =false;
        for (int i=0;i<n;i++){
            if(arr[i]==x){
                a=true;
                break;
            }
        }

        if (a == true){
            System.out.println("element found");
        }
        else {
            System.out.println("element not found");
        }

        }
    }


