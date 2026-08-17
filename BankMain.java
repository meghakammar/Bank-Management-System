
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

        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();

        System.out.println("\nAccount Summary:");
        System.out.println(bank.createAccountSummary());

        System.out.println("\nMinimum Balance Check:");
        System.out.println(bank.hasMinimumBalance(5000));
    }
}
