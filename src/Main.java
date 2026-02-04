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

        //------------------Arithmatic Operator----------------------//
        s=n1+n2;
        m=n1*n2;
        d=n1/n2;
        md=n1%n2;
        System.out.println("Sum of "+n1+" and "+n2+"is: "+s);
        System.out.println("Multiply of "+n1+" and "+n2+" is: "+m);
        System.out.println("Division of "+n1+" and "+n2+" is: "+d);
        System.out.println("Mod of "+n1+" and "+n2+" is: "+md);

    }
}

// public class Greatest
// {
//     public static void main(String[] args)
//     {
//         Scanner inputdata=new Scanner(System.in);
//         int a,b,c;
//         System.out.println("Enter first number:");
//         a=inputdata.nextInt();
//         System.out.println("Enter second number:");
//         b=inputdata.nextInt();
//         System.out.println("Enter third number:");
//         c=inputdata.nextInt();
//         // int greatest=(a>b)?(a>c)?a:c:(b>c)?b:c;
//         // System.out.println("Maximum is:"+greatest);

//     }
// }
