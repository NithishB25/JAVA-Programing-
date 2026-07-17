import java.util.Scanner;
public class array3 
{
    public static void main(String[] args) {
       Scanner sc = new Scanner (System.in);
        int [] a = new int[10];
        for( int i=0;i<10;i++)
        {
            System.out.print(" Enter The index number" + i +":");

        a[i]= sc.nextInt();

        }for(int i = 0;i<10;i++){
        System.out.println("enter your input number "+a[i]);}
    }    
}
