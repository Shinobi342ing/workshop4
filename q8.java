import java.util.Scanner;

/**
 * Write a description of class checkevenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q8
{
    // instance variables - replace the example below with your own
    public static void main(String args[]){
        Scanner a=new Scanner(System.in);
        float gpa;
        do{
        System.out.println("enter gpa");
        gpa=a.nextFloat();
        }while(gpa<0.0 || gpa>4.0);
        if(gpa>3.6){
            System.out.println("A+");
        }else if(gpa>3.2){
            System.out.println("A");
        }else if(gpa>2.8){
            System.out.println("B+");
        }else if(gpa>2.6){
            System.out.println("B");
        }else{
            System.out.println("NG");
        }
    }
        }