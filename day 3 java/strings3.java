
import java.util.Scanner;
public class strings3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the password :");
        String word = sc.nextLine();

        int countnum=0;
        int spl=0;
        int alpa=0;
     for(int i=0;i<word.length();i++)
        {
            char num = word.charAt(i);
            if(num<='0'&& num<='9'){
                countnum++;
            }
            else if (num<='a'&& num<='z') {
                alpa++;
                
            }
            else{
                spl++;
            }
            System.out.println("The number of number :"+countnum);
            System.out.println("Thenumber of alphabet : "+alpa);
            System.out.println("The number of specal character :"+spl);



    }
    }
}
