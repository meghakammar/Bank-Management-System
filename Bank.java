
public class Bank {

    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    // Parameterized Constructor
    Bank(String bankName, int userId, String userName,
            long accountNumber, String accountType, double balance) {

        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    // Method 1: Display Bank Details
    void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }

    // Method 2: Display User Details
    void displayUserDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
    }

    // Method 3: Display Account Details
    void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

    // Method 4: Create Account Summary
    String createAccountSummary() {
        String accountSummary = "Bank Name: " + bankName
                + "\nUser Name: " + userName
                + "\nAccount Number: " + accountNumber
                + "\nAccount Type: " + accountType
                + "\nBalance: " + balance;

        return accountSummary;
    }

    // Method 5: Check Minimum Balance
    boolean hasMinimumBalance(double minimumBalance) {
        boolean result = balance >= minimumBalance;
        return result;
    }
}
