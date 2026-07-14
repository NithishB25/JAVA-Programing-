import java.util.Scanner;
public class amstrong 
{
    public static void main(String[] args) 
    {
        Scanner m = new Scanner(System.in);
        System.out.print("enter any number");

        int amg = m.nextInt();
        
        int temp = amg;
        int sum = 0;

        while (amg>0)
       {
        int digit = amg %10;
        sum = sum + (digit*digit*digit);
        amg= amg/10;

        if (sum==temp) {

            System.out.print(temp + "The given value is an amgstong");
         } else 
                {
                System.out.print(temp + "The given value is not an amgstong");
            }
            
        }

        
        }



    }    

