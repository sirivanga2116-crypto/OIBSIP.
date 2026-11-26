import java.util.ArrayList;

/** Represents a bank account with a PIN, balance and transaction history. */
public class Account {
    private final String userId;
    private final String pin;
    private final String holderName;
    private double balance;
    private final ArrayList<Transaction> history = new ArrayList<>();

    public Account(String userId, String pin, String holderName, double openingBalance) {
        this.userId = userId;
        this.pin = pin;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public String getUserId() { return userId; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public ArrayList<Transaction> getHistory() { return history; }

    public boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public void credit(double amount, String type, String details) {
        balance += amount;
        history.add(new Transaction(type, amount, details));
    }

    /** Returns false (and changes nothing) if funds are insufficient. */
    public boolean debit(double amount, String type, String details) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        history.add(new Transaction(type, amount, details));
        return true;
    }
}
