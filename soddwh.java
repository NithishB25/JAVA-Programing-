import java.util.Scanner;
public class soddwh 
{   
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);
        int a = m.nextInt();
        System.out.print("Enter the limit:");

        int i =1;
        int evensum = 0;
        int oddsum = 0;

        while (i>=a) 
        {
            if (i%2==0) 
            {
            evensum+=i;                
            }
            else
            {
                oddsum+=i;
            
            }
            i++;
            System.out.print("sum of evenvalue"+evensum);
            System.out.print("sum of oddvalue"+oddsum);
            
        }
    }
    
}
