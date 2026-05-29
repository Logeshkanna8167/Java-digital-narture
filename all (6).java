

import java.util.Scanner;
class Factorial {
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in); 
        int a,b=1;
        a= sc.nextInt();
       
        for(int i=1;i<=a;i++){
          b=b*i;
        }
        System.out.println("Factorial of the number "+a+" is "+b);


     
       
    }
}