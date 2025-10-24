import java.util.Scanner;

public class ArrayInput
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] a=new int[7];
        System.out.println("enter the value of array element:");
        for(int i=0;i<=6;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("your output");
        for(int i=0;i<=6;i++){
            System.out.print(a[i] +" ");
        }
    }
}

