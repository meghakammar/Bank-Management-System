
import java.util.Scanner;

public class BankMenu {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create array to store multiple Bank objects
        Bank[] banks = new Bank[3];

        // Create first Bank object
        System.out.println("Enter details for Account 1");

        System.out.print("Enter Bank Name: ");
        String bankName1 = scanner.nextLine();

        System.out.print("Enter User ID: ");
        int userId1 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter User Name: ");
        String userName1 = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        long accountNumber1 = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Enter Account Type (Savings/Current): ");
        String accountType1 = scanner.nextLine();

        System.out.print("Enter Opening Balance: ");
        double balance1 = scanner.nextDouble();
        scanner.nextLine();

        boolean validAccount1
                = balance1 >= 1000
                && (accountType1.equalsIgnoreCase("Savings")
                || accountType1.equalsIgnoreCase("Current"));

        if (validAccount1) {
            banks[0] = new Bank(
                    bankName1,
                    userId1,
                    userName1,
                    accountNumber1,
                    accountType1,
                    balance1
            );

            System.out.println("Account 1 created successfully!");
        } else {
            System.out.println("Invalid account details for Account 1.");
        }

        // Create second Bank object
        System.out.println("\nEnter details for Account 2");

        System.out.print("Enter Bank Name: ");
        String bankName2 = scanner.nextLine();

        System.out.print("Enter User ID: ");
        int userId2 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter User Name: ");
        String userName2 = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        long accountNumber2 = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Enter Account Type (Savings/Current): ");
        String accountType2 = scanner.nextLine();

        System.out.print("Enter Opening Balance: ");
        double balance2 = scanner.nextDouble();
        scanner.nextLine();

        boolean validAccount2
                = balance2 >= 1000
                && (accountType2.equalsIgnoreCase("Savings")
                || accountType2.equalsIgnoreCase("Current"));

        if (validAccount2) {
            banks[1] = new Bank(
                    bankName2,
                    userId2,
                    userName2,
                    accountNumber2,
                    accountType2,
                    balance2
            );

            System.out.println("Account 2 created successfully!");
        } else {
            System.out.println("Invalid account details for Account 2.");
        }

        // Create third Bank object
        System.out.println("\nEnter details for Account 3");

        System.out.print("Enter Bank Name: ");
        String bankName3 = scanner.nextLine();

        System.out.print("Enter User ID: ");
        int userId3 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter User Name: ");
        String userName3 = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        long accountNumber3 = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Enter Account Type (Savings/Current): ");
        String accountType3 = scanner.nextLine();

        System.out.print("Enter Opening Balance: ");
        double balance3 = scanner.nextDouble();
        scanner.nextLine();

        boolean validAccount3
                = balance3 >= 1000
                && (accountType3.equalsIgnoreCase("Savings")
                || accountType3.equalsIgnoreCase("Current"));

        if (validAccount3) {
            banks[2] = new Bank(
                    bankName3,
                    userId3,
                    userName3,
                    accountNumber3,
                    accountType3,
                    balance3
            );

            System.out.println("Account 3 created successfully!");
        } else {
            System.out.println("Invalid account details for Account 3.");
        }

        // Search for an account
        System.out.print("\nEnter Account Number to search: ");
        long searchAccountNumber = scanner.nextLong();

        Bank selectedBank = null;

        // Search the Bank array
        for (Bank bank : banks) {

            if (bank != null
                    && bank.matchesAccountNumber(searchAccountNumber)) {

                selectedBank = bank;
                break;
            }
        }

        // Check whether account was found
        if (selectedBank == null) {

            System.out.println("Account not found.");

        } else {

            System.out.println("\nAccount found successfully!");

            int choice;

            do {

                System.out.println("\n===== BANK MENU =====");
                System.out.println("1. Display Bank Details");
                System.out.println("2. Display User Details");
                System.out.println("3. Display Account Details");
                System.out.println("4. Account Summary");
                System.out.println("5. Check Minimum Balance");
                System.out.println("6. Display Complete Details");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {

                    case 1:
                        selectedBank.displayBankDetails();
                        break;

                    case 2:
                        selectedBank.displayUserDetails();
                        break;

                    case 3:
                        selectedBank.displayAccountDetails();
                        break;

                    case 4:
                        System.out.println("\nAccount Summary:");
                        System.out.println(
                                selectedBank.createAccountSummary()
                        );
                        break;

                    case 5:
                        System.out.print("Enter Minimum Balance: ");
                        double minimumBalance = scanner.nextDouble();

                        boolean result
                                = selectedBank.hasMinimumBalance(minimumBalance);

                        if (result) {
                            System.out.println(
                                    "Minimum balance is maintained."
                            );
                        } else {
                            System.out.println(
                                    "Minimum balance is not maintained."
                            );
                        }
                        break;

                    case 6:
                        System.out.println("\nComplete Account Details:");
                        selectedBank.displayCompleteDetails();
                        break;

                    case 7:
                        System.out.println(
                                "Thank you for using Bank Management System."
                        );
                        break;

                    default:
                        System.out.println(
                                "Invalid choice. Please enter 1 to 7."
                        );
                }

            } while (choice != 7);
        }

        scanner.close();
    }
}
