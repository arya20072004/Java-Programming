import java.util.*;
class Uno 
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        int power = 1;
        for(int i=0;i<n;i++)
        {
            power = power*x;
        }
        System.out.println("The result is: "+power);
    }
}
