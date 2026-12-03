import java.util.Scanner;
public class GuessTheNumber {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

      int secretNumber = 42;
      int guess = 0;

      System.out.println("Welcome to the Guess the Number Game!");
      System.out.print("Enter your guess: ");
      guess = input.nextInt();

      while (guess != secretNumber) {
         if (guess > secretNumber) {
            System.out.println("Too high! Try again.");
         }
         else {
            System.out.println("Too low! Try again.");
         }

         System.out.print("Enter your guess: ");
         guess = input.nextInt();
      }

      System.out.printf("Congratulations! You guessed the secret number %d!%n", secretNumber);
   }
}
