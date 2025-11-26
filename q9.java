import java.util.Scanner;

/**
 * Write a description of class checkevenorodd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q9
{
    // instance variables - replace the example below with your own
    public static void main(String args[]){
        Scanner a=new Scanner(System.in);
        float gpa,att;
        int sc;
        do{
        System.out.println("enter gpa");
        gpa=a.nextFloat();
        System.out.println("enter attdence");
        att=a.nextFloat();
        System.out.println("enter attidue score");
        sc=a.nextInt();
        }while(gpa<0.0 || gpa>4.0 || sc<0 || sc>10 || att>100);
        if(gpa>=3.2 && att>80 &&sc>5){
            if(att>80){
                if(sc>5){
                    System.out.println("u can get scholarship");
                }else{
                        System.out.println("u can't get scholarship cuz low attitude score");
                }
            }else{
                System.out.println("u can't get scholarship cuz low attendence");
            }
        }else{
            System.out.println("u can't get scholarhsip");
        }
    }
        }