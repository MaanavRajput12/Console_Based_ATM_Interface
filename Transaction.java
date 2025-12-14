
import java.time.LocalDateTime;

public class Transaction {
    @SuppressWarnings({"FieldMayBeFinal"})
    private String type;
    @SuppressWarnings("FieldMayBeFinal")
    private double amount;
    @SuppressWarnings("FieldMayBeFinal")
    private LocalDateTime time;

    public Transaction(String deposit, double amount) {
        this.type = deposit;
        this.amount = amount;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return time + " | " + type + " | ₹" + amount;
    }
    
}
