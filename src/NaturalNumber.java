import java.util.Scanner;
public class NaturalNumber
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter n:");
        int n= sc.nextInt();

        int a=1;

        while (a<=n)
        {
            System.out.println(+a);
            a++ ;
        }

    }
}