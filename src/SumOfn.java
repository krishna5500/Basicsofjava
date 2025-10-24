import java.util.Scanner;
public class SumOfn
{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter n:");
        int n=sc.nextByte();
        int num=1;
        int sum=0;
        while(num<=n){
            sum=sum+num;
            num++ ;

        }
        System.out.println("sum of first "  +n+ " natural number is:" +sum);
    }

}
