import java.util.ArrayList;
import java.util.Scanner;

/** Handles all user interaction: login, menu and operations. */
public class ATM {
    private static final int MAX_ATTEMPTS = 3;
    private final Bank bank;
    private final Scanner sc = new Scanner(System.in);

    public ATM(Bank bank) {
        this.bank = bank;
    }

    public void start() {
        System.out.println("=====================================");
        System.out.println("        WELCOME TO THE ATM");
        System.out.println("=====================================");

        Account current = null;
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("Enter User ID: ");
            String id = sc.nextLine().trim();
            System.out.print("Enter PIN: ");
            String pin = sc.nextLine().trim();

            current = bank.login(id, pin);
            if (current != null) break;

            int left = MAX_ATTEMPTS - attempt;
            if (left > 0) {
                System.out.println("Invalid User ID or PIN. Attempts left: " + left + "\n");
            }
        }

        if (current == null) {
            System.out.println("Too many incorrect attempts. Access denied.");
            return;
        }

        System.out.println("\nLogin successful. Welcome, " + current.getHolderName() + "!");
        menuLoop(current);
    }

    private void menuLoop(Account acc) {
        boolean running = true;
        while (running) {
            System.out.println("\n------------- ATM MENU -------------");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Choose an option (1-5): ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": showHistory(acc); break;
                case "2": withdraw(acc); break;
                case "3": deposit(acc); break;
                case "4": transfer(acc); break;
                case "5":
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 5.");
            }
        }
    }

    private void showHistory(Account acc) {
        ArrayList<Transaction> list = acc.getHistory();
        System.out.println("\n--------- TRANSACTION HISTORY ---------");
        if (list.isEmpty()) {
            System.out.println("No transactions in this session yet.");
        } else {
            for (Transaction t : list) {
                System.out.println(t);
            }
        }
        System.out.printf("Current balance: Rs. %.2f%n", acc.getBalance());
    }

    private void withdraw(Account acc) {
        double amount = readAmount("Enter amount to withdraw: ");
        if (amount < 0) return;
        if (acc.debit(amount, "WITHDRAW", "Cash withdrawal")) {
            System.out.printf("Please collect your cash. New balance: Rs. %.2f%n", acc.getBalance());
        } else {
            System.out.println("Insufficient Funds");
        }
    }

    private void deposit(Account acc) {
        double amount = readAmount("Enter amount to deposit: ");
        if (amount < 0) return;
        acc.credit(amount, "DEPOSIT", "Cash deposit");
        System.out.printf("Deposit successful. New balance: Rs. %.2f%n", acc.getBalance());
    }

    private void transfer(Account acc) {
        System.out.print("Enter recipient Account ID: ");
        String id = sc.nextLine().trim();
        Account recipient = bank.getAccount(id);

        if (recipient == null) {
            System.out.println("Recipient account not found.");
            return;
        }
        if (recipient == acc) {
            System.out.println("You cannot transfer to your own account.");
            return;
        }

        double amount = readAmount("Enter amount to transfer: ");
        if (amount < 0) return;

        if (bank.transfer(acc, recipient, amount)) {
            System.out.printf("Transferred Rs. %.2f to %s. New balance: Rs. %.2f%n",
                    amount, recipient.getHolderName(), acc.getBalance());
        } else {
            System.out.println("Insufficient Funds");
        }
    }

    /** Reads a positive amount. Returns -1 if the input is invalid. */
    private double readAmount(String prompt) {
        System.out.print(prompt);
        try {
            double amount = Double.parseDouble(sc.nextLine().trim());
            if (amount <= 0) {
                System.out.println("Amount must be greater than zero.");
                return -1;
            }
            return amount;
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Please enter a number.");
            return -1;
        }
    }
}