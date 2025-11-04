import java.util.*;
public class clacu
{
    public static void main(String arg[])
    {
    int a,b,ans;
    char ch;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter first number:");
    a=sc.nextInt();
    System.out.println("Enter second number:");
    b=sc.nextInt();
    System.out.println("Enter the operator(+,-,*,/):");
    ch=sc.next().charAt(0);
    switch(ch){   
        case '+':
            ans=a+b;
            System.out.println("Addition is:"+ans);
            break;
        case '-':
            ans=a-b;
            System.out.println("Subtraction is:"+ans);
            break;
        case '*':
            ans=a*b;
            System.out.println("Multiplication is:"+ans);
            break;
        case '/':
            if(a==0 || b==0)
            {
                System.out.println("Can't divide by Zero.");
                break;
            }
            else
            {
                ans=a/b;
                System.out.println("Division is:"+ans);
                break;
            }
        default:
            System.out.println("Invalid operator");
        }
    }
}