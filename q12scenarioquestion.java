import java.util.Scanner;

/**
 * Write a description of class checkevenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q12scenarioquestion
{
    // instance variables - replace the example below with your own
    public static void main(String args[]){
        Scanner a=new Scanner(System.in);
        int age,lan;
        do{
        System.out.println("enter age group for child=1, adult=2, senior=3");
        age=a.nextInt();
    }while (age<0 || age>3);
    do{
        System.out.println("enter movie languge 1=hindi 2=english");
        lan=a.nextInt();
    }while(lan<1||lan>2);
        System.out.println("are you student ? 1=yes 2=no");
        int student=a.nextInt();
        System.out.println("Is today a holiday? 1=yes 2=no");
        int holiday=a.nextInt();
        double price;
        if(age==1){
            price=150;
        }else if(age==2){
            price=250;
        }else{
            price=200;
        }
        if( lan==1){
            price=price+50;
        }else if(lan==2){
            price=price+100;
        }else{
            price=price+0;
        }
        if( student==1){
            price=price-price*0.20;
        }
        if( holiday==1){
            price=price-price*15;
        }
        System.out.println("final price=Rs"+price);
        }   
        }