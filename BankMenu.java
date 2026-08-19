
import java.util.Scanner;

public class BankMenu {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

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

        System.out.print("Enter Account Type (Savings/Current): ");
        String accountType = scanner.nextLine();

        System.out.print("Enter Opening Balance: ");
        double balance = scanner.nextDouble();

        Bank bank = new Bank(
                bankName,
                userId,
                userName,
                accountNumber,
                accountType,
                balance
        );

        // Logical operators
        boolean validAccount
                = balance >= 1000
                && (accountType.equalsIgnoreCase("Savings")
                || accountType.equalsIgnoreCase("Current"));

        if (!validAccount) {
            System.out.println("Invalid account details.");
            scanner.close();
            return;
        }

        System.out.println("\nAccount created successfully!");

        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Display Bank Details");
            System.out.println("2. Display User Details");
            System.out.println("3. Display Account Details");
            System.out.println("4. Account Summary");
            System.out.println("5. Check Minimum Balance");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    bank.displayBankDetails();
                    break;

                case 2:
                    bank.displayUserDetails();
                    break;

                case 3:
                    bank.displayAccountDetails();
                    break;

                case 4:
                    System.out.println("\nAccount Summary:");
                    System.out.println(bank.createAccountSummary());
                    break;

                case 5:
                    System.out.print("Enter Minimum Balance: ");
                    double minimumBalance = scanner.nextDouble();

                    boolean result = bank.hasMinimumBalance(minimumBalance);

                    if (result && balance >= minimumBalance) {
                        System.out.println("Minimum balance is maintained.");
                    } else {
                        System.out.println("Minimum balance is not maintained.");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Bank Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1 to 6.");
            }

        } while (choice != 6);

        scanner.close();
    }
}
