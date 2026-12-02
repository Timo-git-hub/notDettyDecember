import java.util.Scanner;
public class RiderWageCalculator {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      System.out.print("Enter the number of successful deliveries (0-100): ");
      int successfulDeliveries = input.nextInt();
      if (successfulDeliveries < 0 || successfulDeliveries > 100) {
         System.out.println("Invalid input. Daily packages range from 0 to 100.");
      } 
      else {
         int dailyWage = calculateWage(successfulDeliveries);
         System.out.printf("The rider's wage for the day is: %d%n", dailyWage);
      }
   }
