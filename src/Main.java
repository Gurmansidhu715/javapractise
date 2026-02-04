import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner inputdata=new Scanner(System.in);
        int n1,n2,s,m,md;
        double d;
        System.out.println("Enter number1:");
        n1=inputdata.nextInt();
        System.out.println("Enter number2:");
        n2=inputdata.nextInt();
        //--------------------Relational Operator------------------------//
        System.out.println(n1 == n2);
        System.out.println(n1 != n2);
        System.out.println(n1 >  n2);
        System.out.println(n1 <  n2);
        System.out.println(n1 >= n2);
        System.out.println(n1 <= n2);

        //------------------Logical Operator--------------------------//
        System.out.println(n1>8 && n2>4);
        System.out.println(n1>8 || n2>4);
        System.out.println(!(n1 > n2));
        System.out.println("Hello");


    }
}


