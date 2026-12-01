import java.util.Scanner;

public class ATMApp {
    private BankAccount account;
    private Scanner sc;

    public ATMApp(BankAccount account) {
        this.account = account;
        this.sc = new Scanner(System.in);
    }

    private void showMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Withdraw");
        System.out.println("2. Deposit");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Choose option: ");
    }

    public void run() {
        System.out.println("Welcome to BankX ATM");
        System.out.print("Please insert your card (enter account number): ");
        String acct = sc.nextLine().trim();
        if (!acct.equals(account.getAccountNumber())) {
            System.out.println("Card not recognized. Exiting.");
            return;
        }
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine().trim();
        if (!account.authenticate(pin)) {
            System.out.println("Authentication failed. Exiting.");
            return;
        }
        System.out.println("Authentication successful.");

        boolean running = true;
        while (running) {
            showMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    withdrawFlow();
                    break;
                case "2":
                    depositFlow();
                    break;
                case "3":
                    System.out.printf("Current balance: ₹%.2f%n", account.getBalance());
                    break;
                case "4":
                    running = false;
                    System.out.println("Thank you for using BankX ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void withdrawFlow() {
        System.out.print("Enter amount to withdraw: ");
        try {
            double amt = Double.parseDouble(sc.nextLine().trim());
            if (amt <= 0) {
                System.out.println("Enter a positive amount.");
                return;
            }
            if (account.withdraw(amt)) {
                System.out.printf("Withdrawal successful. Please collect your cash: ₹%.2f%n", amt);
                System.out.printf("Remaining balance: ₹%.2f%n", account.getBalance());
            } else {
                System.out.println("Withdrawal failed — insufficient balance or invalid amount.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input.");
        }
    }

    private void depositFlow() {
        System.out.print("Enter amount to deposit: ");
        try {
            double amt = Double.parseDouble(sc.nextLine().trim());
            if (amt <= 0) {
                System.out.println("Enter a positive amount.");
                return;
            }
            if (account.deposit(amt)) {
                System.out.printf("Deposit successful. New balance: ₹%.2f%n", account.getBalance());
            } else {
                System.out.println("Deposit failed.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input.");
        }
    }

    public static void main(String[] args) {
        // Create demo account: accountNumber=ACC123, pin=1234, balance=5000
        BankAccount demo = new BankAccount("ACC123", "1234", 5000.00);
        ATMApp atm = new ATMApp(demo);
        atm.run();
    }
}
