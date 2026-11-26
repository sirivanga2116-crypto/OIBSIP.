import java.util.HashMap;

/** Holds all accounts and handles login and transfers between accounts. */
public class Bank {
    private final HashMap<String, Account> accounts = new HashMap<>();

    public void addAccount(Account account) {
        accounts.put(account.getUserId(), account);
    }

    public Account getAccount(String userId) {
        return accounts.get(userId);
    }

    /** Returns the account if ID and PIN match, otherwise null. */
    public Account login(String userId, String pin) {
        Account acc = accounts.get(userId);
        if (acc != null && acc.checkPin(pin)) {
            return acc;
        }
        return null;
    }

    /** Moves money from one account to another. Returns false if funds are insufficient. */
    public boolean transfer(Account from, Account to, double amount) {
        boolean ok = from.debit(amount, "TRANSFER OUT", "To account " + to.getUserId());
        if (ok) {
            to.credit(amount, "TRANSFER IN", "From account " + from.getUserId());
        }
        return ok;
    }
}
