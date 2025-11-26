import java.util.Scanner;

/**
 * Write a description of class checkevenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q6
{
    // instance variables - replace the example below with your own
    public static void main(String args[]){
        System.out.println("enter price");
        Scanner a=new Scanner(System.in);
        float price=a.nextFloat();
        System.out.println("A=60% B=40% C=20% D=10%");
        char discount=a.next().charAt(0);
        float sp;
        if(discount=='A'){
            sp=price-(price*60/100);
        }else if (discount=='B'){
             sp=price-(price*40/100);
        }else if(discount=='C'){
             sp=price-(price*20/100);
        }else if(discount=='D'){
             sp=price-(price*10/100);
        }else{
            System.out.println("no discount");
            sp=price;
        }
        System.out.println("final selling price="+sp);
        }   
        }