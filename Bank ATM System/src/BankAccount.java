import java.util.ArrayList;
import java.time.LocalDateTime;

public abstract class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private String pin;
    private double balance;

    private ArrayList<String> transactionHistory;

    public BankAccount(String accountNumber, String accountHolder,
                       String pin, double balance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.pin = pin;
        this.balance = balance;

        transactionHistory = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Verify ATM PIN
    public boolean verifyPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    // Deposit money
    public void deposit(double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero.");
        }

        balance = balance + amount;

        transactionHistory.add(
                "Deposited: Rs. " + amount +
                        " | Date: " + LocalDateTime.now());

        System.out.println("Money deposited successfully!");
    }

    // Withdraw money
    public void withdraw(double amount)
            throws InvalidAmountException,
            InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient account balance!");
        }

        balance = balance - amount;

        transactionHistory.add(
                "Withdrawn: Rs. " + amount +
                        " | Date: " + LocalDateTime.now());

        System.out.println("Please collect your cash.");
    }

    // Display account details
    public void displayAccountDetails() {

        System.out.println("\n===== ACCOUNT DETAILS =====");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: Rs. " + balance);
    }

    // Display transaction history
    public void displayTransactions() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (int i = 0; i < transactionHistory.size(); i++) {
            System.out.println(transactionHistory.get(i));
        }
    }

    // Abstract method for child classes
    public abstract double calculateInterest();
}
