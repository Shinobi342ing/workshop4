import java.util.Scanner;

/**
 * Write a description of class checkevenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q4
{
    // instance variables - replace the example below with your own
    public static void main(String args[]){
        System.out.println("enter number");
        Scanner a=new Scanner(System.in);
        int n=a.nextInt();
         if(n%5==0 && n%3==0){
            System.out.println("it is divisble by both 3 and 5");
        }else if(n%5==0){
            System.out.println("it is divisble by 5 but not 3");
        }else if (n%3==0){
            System.out.println("it is divisble by 3 but not 5");
        }else{
            System.out.println("it is divisble by none");
        }
    }
}