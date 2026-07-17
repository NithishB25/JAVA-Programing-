import java.util.Scanner;
public class sumofoddnum
{
    public static void main(String[] args) {
        System.out.print("Enter any number for sum of odd numbers :");
        Scanner m = new Scanner(System.in);
        int n = m.nextInt();
        int a = 0;
        for(int i=1;i<n;i+=2)
            a+=i;
        System.out.println(a); 
    }
}
