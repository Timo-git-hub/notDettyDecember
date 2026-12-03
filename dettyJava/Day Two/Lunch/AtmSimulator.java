import java.util.Scanner;

public class AtmSimulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = 1000.0;
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Enter deposit amount: ");
                double amount = input.nextDouble();

                if (amount > 0) {
                    balance = balance + amount;
                    System.out.printf("Deposited %.2f. New balance: %.2f%n", amount, balance);
                } else {
                    System.out.println("Deposit amount must be greater than 0.");
                }
            } else if (choice == 2) {
                System.out.print("Enter withdrawal amount: ");
                double amount = input.nextDouble();

                if (amount <= 0) {
                    System.out.println("Withdrawal amount must be greater than 0.");
                } else if (amount > balance) {
                    System.out.printf("Insufficient funds! Available balance: %.2f%n", balance);
                } else {
                    balance = balance - amount;
                    System.out.printf("Withdrew %.2f. New balance: %.2f%n", amount, balance);
                }
            } else if (choice == 3) {
                System.out.printf("Current balance: %.2f%n", balance);
            } else if (choice == 4) {
                System.out.println("Thank you for using the ATM. Goodbye!");
            } else {
                System.out.println("Invalid option. Please choose between 1 and 4.");
            }
        }

        input.close();
    }
}
