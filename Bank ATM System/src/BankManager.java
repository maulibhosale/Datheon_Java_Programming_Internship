import java.util.ArrayList;

public class BankManager {

    private ArrayList<BankAccount> accounts;

    public BankManager() {
        accounts = new ArrayList<>();
    }

    // Create a Savings Account
    public void createSavingsAccount(String accountNumber,
                                     String accountHolder,
                                     String pin,
                                     double balance) {

        if (findAccount(accountNumber) != null) {
            System.out.println("Account number already exists!");
            return;
        }

        SavingsAccount account = new SavingsAccount(
                accountNumber, accountHolder, pin, balance);

        accounts.add(account);

        System.out.println("Savings Account created successfully!");
    }

    // Create a Current Account
    public void createCurrentAccount(String accountNumber,
                                     String accountHolder,
                                     String pin,
                                     double balance) {

        if (findAccount(accountNumber) != null) {
            System.out.println("Account number already exists!");
            return;
        }

        if (balance < 1000) {
            System.out.println(
                    "Minimum opening balance for Current Account is Rs. 1000.");
            return;
        }

        CurrentAccount account = new CurrentAccount(
                accountNumber, accountHolder, pin, balance);

        accounts.add(account);

        System.out.println("Current Account created successfully!");
    }

    // Search account using account number
    public BankAccount findAccount(String accountNumber) {

        for (int i = 0; i < accounts.size(); i++) {

            if (accounts.get(i).getAccountNumber()
                    .equals(accountNumber)) {

                return accounts.get(i);
            }
        }

        return null;
    }

    // Display all accounts
    public void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts registered yet.");
            return;
        }

        System.out.println("\n===== ALL BANK ACCOUNTS =====");

        for (int i = 0; i < accounts.size(); i++) {
            accounts.get(i).displayAccountDetails();
        }
    }
}
