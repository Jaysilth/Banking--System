import java.util.Scanner; // Import Scanner class for user input

public class Main {

    // Create ONE Scanner object to read input from the console
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Java Banking Program for beginners using methods

        // Variable to store the user's account balance
        double balance = 0;

        // Controls whether the program keeps running
        boolean isRunning = true;

        // Stores the user's menu choice
        int choice;

        // Main program loop (runs until user chooses Exit)
        while (isRunning) {

            // Display menu
            System.out.println("********************");
            System.out.println("WELCOME TO GOD BANK");
            System.out.println("*********************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("********************");

            // Ask user for menu choice
            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            // Process user's choice using switch expression
            switch (choice) {
                case 1 -> showBalance(balance);                 // Display balance
                case 2 -> balance += deposit();                 // Add deposit to balance
                case 3 -> balance -= withdraw(balance);         // Subtract withdrawal
                case 4 -> isRunning = false;                    // Exit program
                default -> System.out.println("Invalid Choice");// Handle wrong input
            }
        }

        // Exit message
        System.out.println("********************");
        System.out.println("Thank you, have a nice day!");
        System.out.println("*********************");

        // Close scanner to free resources
        scanner.close();
    }

    // Method to display the current balance
    static void showBalance(double balance) {
        System.out.println("********************");
        System.out.printf("$%.2f\n", balance); // Print balance with 2 decimal places
    }

    // Method to handle deposits
    static double deposit() {
        double amount;

        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        // Prevent negative deposits
        if (amount < 0) {
            System.out.println("Amount cannot be negative");
            return 0;
        } else {
            return amount;
        }
    }

    // Method to handle withdrawals
    static double withdraw(double balance) {
        double amount;

        System.out.print("Enter the amount to be withdrawn: ");
        amount = scanner.nextDouble();

        // Check for insufficient funds
        if (amount > balance) {
            System.out.println("INSUFFICIENT BALANCE");
            return 0;
        }
        // Prevent negative withdrawals
        else if (amount < 0) {
            System.out.println("Amount cannot be negative");
            return 0;
        }
        // Valid withdrawal
        else {
            return amount;
        }
    }
}

