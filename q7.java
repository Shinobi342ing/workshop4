import java.util.Scanner;

/**
 * Write a description of class checkevenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q7
{
    // instance variables - replace the example below with your own
    public static void main(String args[]){
        System.out.println("enter price");
        Scanner a=new Scanner(System.in);
        float price=a.nextFloat();
        System.out.println("A=60% B=40% C=20% D=10%");
        char discount=a.next().charAt(0);
        switch(discount){
            case 'A':System.out.println(price-(price*60/100)); break;
            case 'B':System.out.println(price-(price*40/100)); break;
            case 'C':System.out.println(price-(price*20/100)); break;
            case 'D':System.out.println(price-(price*10/100)); break;
            default :System.out.println("no discount"+price); 
        }
        }   
        }