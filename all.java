
import java.util.Scanner;
class all {
    public static void main(String[] args) {
        int a,b,c;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b= sc.nextInt();
        System.out.println("Choose 1 2 3 4 for + - * / ");
        c= sc.nextInt();
        switch(c){
            case 1:
                  System.out.println("Addition = " + (a+b) );
                  break;
            case 2:
                  System.out.println("Substraction = " + (a-b) );
                  break;
            case 3:
                  System.out.println("Multiplication = " + (a*b) );
                  break;
            case 4:
                  System.out.println("Division= " + (a/b ));
                  break;    
            default:
                  System.out.println("Enter a valid option ");
                  break;
        }
    }
}