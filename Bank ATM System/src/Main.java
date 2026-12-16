import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static BankManager bankManager = new BankManager();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== BANK ATM SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Login to ATM");
            System.out.println("4. Display All Accounts");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    createSavingsAccount();
                    break;

                case 2:
                    createCurrentAccount();
                    break;

                case 3:
                    loginToATM();
                    break;

                case 4:
                    bankManager.displayAllAccounts();
                    break;

                case 5:
                    System.out.println("Thank you for using our Bank ATM!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }

    // Create Savings Account
    public static void createSavingsAccount() {

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Create 4-digit PIN: ");
        String pin = sc.nextLine();

        if (!pin.matches("[0-9]{4}")) {
            System.out.println("PIN must contain exactly 4 digits.");
            return;
        }

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        if (balance < 0) {
            System.out.println("Balance cannot be negative.");
            return;
        }

        bankManager.createSavingsAccount(
                accountNumber, name, pin, balance);
    }

    // Create Current Account
    public static void createCurrentAccount() {

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Create 4-digit PIN: ");
        String pin = sc.nextLine();

        if (!pin.matches("[0-9]{4}")) {
            System.out.println("PIN must contain exactly 4 digits.");
            return;
        }

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        bankManager.createCurrentAccount(
                accountNumber, name, pin, balance);
    }

    // Login to ATM
    public static void loginToATM() {

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();

        BankAccount account =
                bankManager.findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter your 4-digit PIN: ");
        String pin = sc.nextLine();

        if (!account.verifyPin(pin)) {
            System.out.println("Incorrect PIN!");
            return;
        }

        System.out.println("\nWelcome, " + account.getAccountHolder() + "!");

        atmMenu(account);
    }

    // ATM Menu
    public static void atmMenu(BankAccount account) {

        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Account Details");
            System.out.println("5. Transaction History");
            System.out.println("6. Calculate Interest");
            System.out.println("7. Logout");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        System.out.println(
                                "Available Balance: Rs. " +
                                        account.getBalance());
                        break;

                    case 2:
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();
                        sc.nextLine();

                        account.deposit(depositAmount);
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = sc.nextDouble();
                        sc.nextLine();

                        account.withdraw(withdrawAmount);
                        break;

                    case 4:
                        account.displayAccountDetails();
                        break;

                    case 5:
                        account.displayTransactions();
                        break;

                    case 6:
                        System.out.println(
                                "Calculated Interest: Rs. " +
                                        account.calculateInterest());
                        break;

                    case 7:
                        System.out.println("Logged out successfully!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InvalidAmountException |
                     InsufficientBalanceException e) {

                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 7);
    }
}
