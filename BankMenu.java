
import java.util.Scanner;

public class BankMenu {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // =====================================================
        // STEP 1: RECEIVE NUMBER OF ACCOUNTS
        // =====================================================
        System.out.print("Enter number of accounts: ");
        int numberOfAccounts = scanner.nextInt();
        scanner.nextLine();

        // =====================================================
        // STEP 2: CREATE BANK ARRAY
        // =====================================================
        Bank[] bankAccounts = new Bank[numberOfAccounts];

        // =====================================================
        // STEP 3: CREATE AND STORE BANK OBJECTS
        // =====================================================
        for (int i = 0; i < numberOfAccounts; i++) {

            System.out.println("\n===== ENTER DETAILS FOR ACCOUNT "
                    + (i + 1) + " =====");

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
            scanner.nextLine();

            // Validate account details
            boolean validAccount
                    = balance >= 1000
                    && (accountType.equalsIgnoreCase("Savings")
                    || accountType.equalsIgnoreCase("Current"));

            if (validAccount) {

                bankAccounts[i] = new Bank(
                        bankName,
                        userId,
                        userName,
                        accountNumber,
                        accountType,
                        balance
                );

                System.out.println(
                        "Account " + (i + 1)
                        + " created successfully!"
                );

            } else {

                System.out.println(
                        "Invalid account details for Account "
                        + (i + 1)
                );
            }
        }

        // =====================================================
        // STEP 4: BANK MENU
        // =====================================================
        int choice;

        do {

            System.out.println("\n==============================");
            System.out.println("        BANK MENU");
            System.out.println("==============================");
            System.out.println("1. Display All Account Details");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Summary");
            System.out.println("6. Check Minimum Balance");
            System.out.println("0. Exit");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                // =================================================
                // OPTION 1: DISPLAY ALL ACCOUNT DETAILS
                // =================================================
                case 1:

                    System.out.println(
                            "\n===== ALL ACCOUNT DETAILS ====="
                    );

                    for (int i = 0; i < numberOfAccounts; i++) {

                        if (bankAccounts[i] != null) {

                            System.out.println(
                                    "\n----- Account " + (i + 1)
                                    + " -----"
                            );

                            bankAccounts[i].displayCompleteDetails();
                        }
                    }

                    break;

                // =================================================
                // OPTION 2: DEPOSIT AMOUNT
                // =================================================
                case 2:

                    System.out.print("Enter account number: ");
                    long selectedAccountNumber = scanner.nextLong();

                    Bank selectedAccount = null;

                    // Search for the account
                    for (int i = 0; i < numberOfAccounts; i++) {

                        if (bankAccounts[i] != null
                                && bankAccounts[i]
                                        .matchesAccountNumber(
                                                selectedAccountNumber)) {

                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {

                        System.out.println("Account not found.");

                    } else {

                        System.out.print("Enter deposit amount: ");
                        double depositAmount = scanner.nextDouble();

                        boolean depositResult
                                = selectedAccount.deposit(depositAmount);

                        if (depositResult) {

                            System.out.println("Deposit successful.");

                            System.out.println(
                                    "Updated Balance: "
                                    + selectedAccount.checkBalance()
                            );

                        } else {

                            System.out.println("Deposit failed.");
                        }
                    }

                    break;

                // =================================================
                // OPTION 3: WITHDRAW AMOUNT
                // =================================================
                case 3:

                    System.out.print("Enter account number: ");
                    selectedAccountNumber = scanner.nextLong();

                    selectedAccount = null;

                    // Search for the account
                    for (int i = 0; i < numberOfAccounts; i++) {

                        if (bankAccounts[i] != null
                                && bankAccounts[i]
                                        .matchesAccountNumber(
                                                selectedAccountNumber)) {

                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {

                        System.out.println("Account not found.");

                    } else {

                        System.out.print("Enter withdrawal amount: ");
                        double withdrawalAmount = scanner.nextDouble();

                        boolean withdrawalResult
                                = selectedAccount.withdraw(
                                        withdrawalAmount
                                );

                        if (withdrawalResult) {

                            System.out.println(
                                    "Withdrawal successful."
                            );

                            System.out.println(
                                    "Updated Balance: "
                                    + selectedAccount.checkBalance()
                            );

                        } else {

                            System.out.println(
                                    "Withdrawal failed."
                            );
                        }
                    }

                    break;

                // =================================================
                // OPTION 4: CHECK BALANCE
                // =================================================
                case 4:

                    System.out.print("Enter account number: ");
                    selectedAccountNumber = scanner.nextLong();

                    selectedAccount = null;

                    // Search for the account
                    for (int i = 0; i < numberOfAccounts; i++) {

                        if (bankAccounts[i] != null
                                && bankAccounts[i]
                                        .matchesAccountNumber(
                                                selectedAccountNumber)) {

                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {

                        System.out.println("Account not found.");

                    } else {

                        System.out.println(
                                "Current Balance: "
                                + selectedAccount.checkBalance()
                        );
                    }

                    break;

                // =================================================
                // OPTION 5: DISPLAY ACCOUNT SUMMARY
                // =================================================
                case 5:

                    System.out.print("Enter account number: ");
                    selectedAccountNumber = scanner.nextLong();

                    selectedAccount = null;

                    // Search for the account
                    for (int i = 0; i < numberOfAccounts; i++) {

                        if (bankAccounts[i] != null
                                && bankAccounts[i]
                                        .matchesAccountNumber(
                                                selectedAccountNumber)) {

                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {

                        System.out.println("Account not found.");

                    } else {

                        String summary
                                = selectedAccount.createAccountSummary();

                        System.out.println(
                                "\n===== ACCOUNT SUMMARY ====="
                        );

                        System.out.println(summary);
                    }

                    break;

                // =================================================
                // OPTION 6: CHECK MINIMUM BALANCE
                // =================================================
                case 6:

                    System.out.print("Enter account number: ");
                    selectedAccountNumber = scanner.nextLong();

                    selectedAccount = null;

                    // Search for the account
                    for (int i = 0; i < numberOfAccounts; i++) {

                        if (bankAccounts[i] != null
                                && bankAccounts[i]
                                        .matchesAccountNumber(
                                                selectedAccountNumber)) {

                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {

                        System.out.println("Account not found.");

                    } else {

                        System.out.print(
                                "Enter required minimum balance: "
                        );

                        double minimumBalance
                                = scanner.nextDouble();

                        boolean minimumBalanceResult
                                = selectedAccount.hasMinimumBalance(
                                        minimumBalance
                                );

                        if (minimumBalanceResult) {

                            System.out.println(
                                    "Account maintains the "
                                    + "required minimum balance."
                            );

                        } else {

                            System.out.println(
                                    "Account does not maintain "
                                    + "the required minimum balance."
                            );
                        }
                    }

                    break;

                // =================================================
                // OPTION 0: EXIT
                // =================================================
                case 0:

                    System.out.println(
                            "\nThank you for using "
                            + "Bank Management System."
                    );

                    break;

                // =================================================
                // INVALID OPTION
                // =================================================
                default:

                    System.out.println(
                            "Invalid choice. Please enter "
                            + "a number from 0 to 6."
                    );
            }

        } while (choice != 0);

        scanner.close();
    }
}
