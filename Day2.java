
package Day2;
import java.util.Scanner;
import java.util.Random;
public class Day2 {
    public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
     Random ran = new Random();
     int guess;
     int Attempts = 0;
     int min = 1;
     int max = 25;
     int RandomNumber = ran.nextInt((max - min) + 1)+ min;
     
     
        System.out.println("===============OwO===============");
        System.out.println("=Welcome to Guessing Number Game=");
        System.out.println("===============OvO===============");
        System.out.println("Start:");
        System.out.println("Guess the number between 1-25");
        
        
        do{
            System.out.print("Enter a guess: ");
            guess = in.nextInt();
            Attempts++;
            
            if(guess < RandomNumber){
                System.out.println("TOO LOW! Try Again :)");
            }
            else if(guess >= 26){
                System.out.println("This number is invalid: try again to 1 to 25 :) ");
            }
            else if(guess > RandomNumber){
            System.out.println("TOO HIGH! Try Again :)");
        }
            else{
                System.out.println("CORRECT! The number Was " + RandomNumber);
                System.out.println("Numbers of Attempts " + Attempts);
            }
            
        }while(guess != RandomNumber);
        
        System.out.println("Conrats You have won!");
    }
}
