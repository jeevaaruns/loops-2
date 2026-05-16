import java.util.Scanner;

public class Loops_2{
    public static void main(String[] args){
      Scanner scn = new Scanner(System.in);
      
      System.out.print("Enter The Number Of Test cases (t) : ");
      int t = scn.nextInt();
      
      for (int i =1; i<=t; i++){
          System.out.print("Enter Number " + i + " : ");
          int n = scn.nextInt();
          
          int count =0;
          for (int div =2; div *div<=n; div++){
              if(n%div==0){
                  count++;
                  break;
              }
              
              
              
          }
          if (n<=1){
              System.out.println("not prime");
          }
          
          else if (count==0){
              System.out.println("prime");
              
          }
          else{
              System.out.println("not prime");
          }
        
        System.out.print("Enter the number : ");
        int n1 = scn.nextInt();
        
        for (int div1 = 2; div1 * div1<=n1 ; div1++){
            while (n1 % div1 == 0){
                n1 = n1/div1;
                System.out.println(div1 + " ");
            }
            
        }
        if (n != 1){
            System.out.println(n1);
        }
      }
    }
}


