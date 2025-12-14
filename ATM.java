import java.util.Scanner;
public class ATM {
    public User user;
    private Scanner sc = new Scanner(System.in);

    public ATM(User user){
        this.user = user;
    }

    public void start(){
    int choice;
    do { 
        System.out.println("\n1. Withdraw");
        System.out.println("2. Deposit");
        System.out.println("3. Transaction History");
        System.out.println("4. Balance");
        System.out.println("5. Quit");
        System.out.print("Choice: ");

        choice = sc.nextInt();

        switch (choice) {
            case 1 -> withdraw();
            case 2 -> deposit();
            case 3 -> history();
            case 4 -> System.out.println("Balance: ₹" + user.getBalance());
            case 5 -> System.out.println("Thank you!");
            default -> System.out.println("Invalid choice");}
        } while (choice != 5);
    }

    private void withdraw(){
    System.out.print("Enter amount to withdraw: ₹");
    double amount = sc.nextDouble();
    if(user.withdraw(amount)){
        System.out.println("Withdrawal successful.");
        } else {
        System.out.println("Insufficient balance.");
        }
    }

    private void deposit(){
    System.out.print("Enter amount to deposit:");
    double amount = sc.nextDouble();
    user.deposit(amount);
    System.out.println("Deposit successful.");
    }
    private void history(){
        user.getHistory().forEach(System.out::println);}

}

