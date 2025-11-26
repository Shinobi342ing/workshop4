import java.util.Scanner;

/**
 * Write a description of class checkevenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q2
{
    // instance variables - replace the example below with your own
    public static void main(String args[]){
        System.out.println("enter number");
        Scanner a=new Scanner(System.in);
        int n=a.nextInt();
        if(n%2==0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }
    }
}