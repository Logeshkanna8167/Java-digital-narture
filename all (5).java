

import java.util.Scanner;
class Operator {
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in); 
        int a,b;
        a= sc.nextInt();
        b= sc.nextInt();
       
        
        System.out.println(a+b*5-4/2);
        System.out.println("Here the operator follows the precedence of divsion multiplication addition and substraction BODMAS rule ");
     
       
    }
}