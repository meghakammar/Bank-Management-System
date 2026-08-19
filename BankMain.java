
public class BankMain {

    public static void main(String[] args) {

        Bank bank = new Bank(
                "State Bank of India",
                101,
                "Megha",
                1234567890L,
                "Savings",
                10000.0
        );

        // Existing Bank Details
        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();

        // Existing Account Summary
        System.out.println("\nAccount Summary:");
        System.out.println(bank.createAccountSummary());

        // Existing Minimum Balance Check
        System.out.println("\nMinimum Balance Check:");
        System.out.println(bank.hasMinimumBalance(5000));

        // Method 6: Deposit
        System.out.println("\nDeposit:");
        boolean depositResult = bank.deposit(2000);

        if (depositResult) {
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Deposit failed!");
        }

        // Method 7: Withdraw
        System.out.println("\nWithdraw:");
        boolean withdrawResult = bank.withdraw(3000);

        if (withdrawResult) {
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Withdrawal failed!");
        }

        // Method 8: Check Balance
        System.out.println("\nCurrent Balance:");
        System.out.println(bank.checkBalance());
    }
}
