import java.util.*;
class prac7
{
    public static void factorial(int n)
    {
        if(n<0)
        {
            System.out.println("Invalid Number");
        }
        int factorial = 1;
        for(int i=n;i>=1;i--)
        {
            factorial=factorial*i;
        }
        System.out.println(factorial);
        return;
    }     
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        System.out.print("Factorial of the number is: ");
        factorial(n);
    }    
}