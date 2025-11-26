import java.util.Scanner;

/**
 * Write a description of class checkevenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q3
{
    // instance variables - replace the example below with your own
    public static void main(String args[]){
        System.out.println("enter number");
        Scanner a=new Scanner(System.in);
        int n=a.nextInt();
        if(n==0){
            System.out.println("0");
        }else if (n>0){
            System.out.println("postive");
        }else{
            System.out.println("negative");
        }
    }
}