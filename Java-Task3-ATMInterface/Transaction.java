import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Represents a single transaction (deposit, withdraw, transfer). */
public class Transaction {
    private final String type;
    private final double amount;
    private final String details;
    private final LocalDateTime time;

    public Transaction(String type, double amount, String details) {
        this.type = type;
        this.amount = amount;
        this.details = details;
        this.time = LocalDateTime.now();
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getDetails() { return details; }
    public LocalDateTime getTime() { return time; }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return String.format("%s | %-12s | Rs. %10.2f | %s",
                time.format(f), type, amount, details);
    }
}
