import java.util.Scanner;

/**
 * Write a description of class exam here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q1
{ 
    public static void main(String args[]){
        Scanner a=new Scanner(System.in);
        System.out.println("enter marks");
        float marks=a.nextFloat();
        if(marks>35){
            System.out.println("you passed");
        }else{
            System.out.println("you failed");
        }
    }
}