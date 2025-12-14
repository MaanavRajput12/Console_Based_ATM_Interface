import java.util.*;

public class User{
    @SuppressWarnings("unused")
    private final String userId;
    private final int pin;
    private double balance;
    private final List<Transaction> transactionHistory;

    public User(String userId, int pin, double balance){
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }

    public boolean validatePin(int pin){return this.pin==pin;}
    public double getBalance(){return balance;}
    public void deposit(double amount){balance += amount;
        transactionHistory.add(new Transaction("Deposit", amount));}

    public boolean withdraw(double amount){
        if(amount<= balance){
            balance -= amount;
            transactionHistory.add(new Transaction("Withdraw", amount));
            return true;
        }
        return false;
    }

    public List<Transaction> getHistory(){return transactionHistory;}

}