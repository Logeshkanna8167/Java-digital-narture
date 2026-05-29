

import java.util.Scanner;
    class MLD{
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in); 
        int a,b,c;
        a= sc.nextInt();
        b= sc.nextInt();
        c= sc.nextInt();
        
        int c1=add(2,4);
        System.out.println(c1);
        double c2=add(4.5,5.9);
        System.out.println(c2);
        int c3=add(3,4,5);
        System.out.println(c3);
    }

        
        public static int add(int a ,int b){
            System.out.println("Two integer ");
            return (a+b);
        }
        public static double add(double a ,double b){
            System.out.println("Two doubles");
            return (a+b);
        }
        public static int add(int a ,int b , int c){
            System.out.println("Three integer");
            return (a+b+c);
        }
        
    
}