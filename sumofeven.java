 import java.util.Scanner;
 public class sumofeven 
 {


    public static void main(String[] args) {
        System.out.print("Enter any number for sum of Even numbers :");
        Scanner m = new Scanner(System.in);
        int n = m.nextInt();
        int a = 0;
        for(int i=0;i<n;i+=2)
            a+=i;
        System.out.println(a); 
    }
}


