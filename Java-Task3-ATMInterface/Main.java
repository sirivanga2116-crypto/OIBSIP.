/** Entry point: creates the bank with sample accounts and starts the ATM. */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.addAccount(new Account("user1", "1234", "Siri", 5000));
        bank.addAccount(new Account("user2", "4321", "Sagar", 3000));

        ATM atm = new ATM(bank);
        atm.start();
    }
}