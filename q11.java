import java.util.Scanner;

/**
 * Write a description of class checkevenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q11
{
    // instance variables - replace the example below with your own
    public static void main(String args[]){
        Scanner a=new Scanner(System.in);
        System.out.println("enter income");
        double income=a.nextDouble();
        double tax;
        if (income <= 500000) {
            tax = income * 0.01;
        } 
        else if (income <= 700000) {
            tax = 5000 + income * 0.10;
        } 
        else if (income <= 1000000) {
            tax = 15000 + income * 0.20;
        } 
        else if (income <= 2000000) {
            tax = 35000 + income * 0.30;
        } 
        else if (income <= 5000000) {
            tax = 335000 + income* 0.36;
        } 
        else {
            tax = 1135000 + income * 0.39;
        }
        
        System.out.println("income tax: "+tax);
        
            
        }   
        }