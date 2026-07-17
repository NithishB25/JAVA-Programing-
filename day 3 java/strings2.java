import java.util.Scanner;
public class strings2 {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER A WORD :");
        String word = sc.nextLine();

        int count = 0;
        for (int  i = 0; i < word.length() ;i++ ){
        Character vow = word.charAt(i);

        if (vow =='a' || vow == 'e'|| vow == 'i' || vow == 'o' || vow == 'u'){
            count ++;
            
        }
           System.out.println("THe count of vovels are : "+count);}
    }
        
    }
    

