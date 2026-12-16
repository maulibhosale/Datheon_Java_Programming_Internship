public class CurrentAccount extends BankAccount {

    private double minimumBalance;

    public CurrentAccount(String accountNumber, String accountHolder,
                          String pin, double balance) {

        super(accountNumber, accountHolder, pin, balance);

        minimumBalance = 1000.0;
    }

    @Override
    public double calculateInterest() {

        return 0;
    }

    @Override
    public void withdraw(double amount)
            throws InvalidAmountException,
            InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero.");
        }

        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientBalanceException(
                    "Minimum balance of Rs. " +
                            minimumBalance + " must be maintained.");
        }

        super.withdraw(amount);
    }

    public void displayCurrentDetails() {

        displayAccountDetails();

        System.out.println("Account Type: Current Account");
        System.out.println("Minimum Balance: Rs. " + minimumBalance);
    }
}
