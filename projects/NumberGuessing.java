import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;


public class NumberGuessing{
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();
    
            int number = random.nextInt(1, 100);
            int userGuess = scanner.nextInt();
            int chances= 5;
             
            while(userGuess != number & chances!=0){
                if(userGuess>number){
                    System.out.print("The number is less than "+userGuess+"\nTry again:");
                    userGuess = scanner.nextInt();
                    chances--;
                }
                else{
                    System.out.print("The number is greater than "+userGuess+"\nTry again:");
                    userGuess = scanner.nextInt();
                    chances--;
                }
            }
            if(userGuess == number){
            System.out.println("You got it right!");
            }
            else{
                System.out.println("You lost! It was "+number);
            }

        scanner.close();
        } catch (InputMismatchException e) {
            System.out.println("Type missmatch! Enter an integer!");
        }
    }
}
