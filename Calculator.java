import java.util.Scanner;

public class Calculator {
    public static void main(String arg[])
    {
        
        Scanner scanner =new Scanner(System.in);
        System.out.print("Enter First Number : "); 
        int value1= scanner.nextInt();

         System.out.print("Enter Next Number : "); 
        int value2= scanner.nextInt();
          
        System.out.println("Choose any no +,-,*,/ : ");
        String no=scanner.next();
        if(no.equals("+"))
        {
        
        System.out.println(value1+value2);
         }
         else if(no.equals("-"))
        {
       
        System.out.println(value1-value2);
         }
         else  if(no.equals("*"))
        {
        
        System.out.println(value1*value2);
         }
        else if(no.equals("/"))
        {
        if(value2 == 0) {
         System.out.println("Cannot divide by 0");
        } else {
        System.out.println(value1 / value2);
        }
         }

       else
        System.out.println("Input is incorrect");

        scanner.close();

                
        

        

    }
    
}
