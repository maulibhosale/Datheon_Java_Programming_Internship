public class SavingsAccount extends BankAccount {

    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder,
                          String pin, double balance) {

        super(accountNumber, accountHolder, pin, balance);

        interestRate = 4.0;
    }

    @Override
    public double calculateInterest() {

        double interest = getBalance() * interestRate / 100;

        return interest;
    }

    public void displaySavingsDetails() {

        displayAccountDetails();

        System.out.println("Account Type: Savings Account");
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Annual Interest: Rs. " + calculateInterest());
    }
}
