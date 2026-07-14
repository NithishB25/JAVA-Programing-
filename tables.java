import java.util.Scanner;
public class tables
{
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);
        int n = m.nextInt();
        for(int i=1;i<=10;i++)
            System.out.println(n+" x "+i+" = "+i*n); 
    }
}
