import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter User ID: ");
            String userId = sc.next();

            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            User user = BankAccount.authenticate(userId, pin);
            if (user != null) {
                ATM atm = new ATM(user);
                atm.start();
            } else {
                System.out.println("Authentication failed. Exiting.");
            }
        }
    }
}
