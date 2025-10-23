import java.util.Scanner;
import java.util.Random;
public class dice{
 public static void main(String[] args){
    Random rand = new Random();
    int roll1 = rand.nextInt(6)+1;
    int roll2 = rand.nextInt(6)+1;
    String one = "+--------+\n|        |\n|    0   |\n|        |\n+--------+";
    String two = "+--------+\n|  0     |\n|        |\n|     0  |\n+--------+";
    String three = "+--------+\n|  0     |\n|    0   |\n|     0  |\n+--------+";    
    String four = "+--------+\n| 0   0  |\n|        |\n|  0   0 |\n+--------+";    
    String five = "+--------+\n| 0   0  |\n|   0    |\n|  0  0  |\n+--------+";    
    String six = "+--------+\n| 0 0 0  |\n|        |\n|  0 0 0 |\n+--------+";        
    Scanner sc = new Scanner(System.in);
    System.out.println("Would you like to roll the dice (y/n): ");
    String roll = sc.nextLine();
    if (roll.equals("y")){
        if (roll1==1){
            System.out.println("Die 1 \n" + one);
        }
        if (roll2==1){
            System.out.println("Die 2 \n" + one);
        }
        if (roll1==2){
            System.out.println("Die 1 \n" + two);
        }
        if (roll2==2){
            System.out.println("Die 2 \n" + two);
        }
        if (roll1==3){
            System.out.println("Die 1 \n" + three);
        }
        if (roll2==3){
            System.out.println("Die 2 \n" + three);
        }
        if (roll1==4){
            System.out.println("Die 1 \n" + four);
        }
        if (roll2==4){
            System.out.println("Die 2 \n" + four);
        }
        if (roll1==5){
            System.out.println("Die 1 \n" + five);
        }
        if (roll2==5){
            System.out.println("Die 2 \n" + five);
        }
        if (roll1==6){
            System.out.println("Die 1 \n" + six);
        }
        if (roll2==6){
            System.out.println("Die 2 \n" + six);
        }
    }
    if (roll.equals("n")){
        System.out.println("GoodBYE!");
    }
    
 
    sc.close();
    
 }   
}
