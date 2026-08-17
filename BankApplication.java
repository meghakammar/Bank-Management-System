
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Receive Account Information
        System.out.print("Enter Bank Name: ");
        String bankName = scanner.nextLine();

        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter User Name: ");
        String userName = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        long accountNumber = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Enter Account Type: ");
        String accountType = scanner.nextLine();

        System.out.print("Enter Opening Balance: ");
        double balance = scanner.nextDouble();

        // Create Bank Object
        Bank bank = new Bank(
                bankName,
                userId,
                userName,
                accountNumber,
                accountType,
                balance
        );

        // Display Bank Details
        bank.displayBankDetails();

        // Display User Details
        bank.displayUserDetails();

        // Display Account Details
        bank.displayAccountDetails();

        // Generate Account Summary
        String accountSummary = bank.createAccountSummary();
        System.out.println("\nAccount Summary:");
        System.out.println(accountSummary);

        // Check Minimum Balance
        System.out.print("\nEnter Minimum Balance: ");
        double minimumBalance = scanner.nextDouble();

        boolean result = bank.hasMinimumBalance(minimumBalance);

        if (result) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }

        // Close Scanner
        scanner.close();
    }
}
