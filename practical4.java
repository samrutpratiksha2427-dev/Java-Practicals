
import java.util.Scanner;

// Custom Checked Exception
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

// Account Class
class Account {

    private double balance;

    static int userCount = 0;

    // Static block
    static {
        System.out.println("ATM System Started");
    }

    // Constructor
    Account(double balance) {
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }

        balance = balance + amount;
        userCount++;

        System.out.println("Amount deposited successfully.");
    }

    // Withdraw method
    void withdraw(double amount) throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient Balance!"
            );
        }

        balance = balance - amount;
        userCount++;

        System.out.println("Amount withdrawn successfully.");
    }

    // Balance inquiry
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Static method
    static void displayUserCount() {
        System.out.println("Total Users Performed Transactions: " + userCount);
    }
}

// Main Class
public class practical4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account a = new Account(5000);

        int choice;

        do {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display User Count");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();
                        a.deposit(deposit);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        double withdraw = sc.nextDouble();
                        a.withdraw(withdraw);
                        break;

                    case 3:
                        a.checkBalance();
                        break;

                    case 4:
                        Account.displayUserCount();
                        break;

                    case 5:
                        System.out.println("Thank you for using ATM!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());

            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            }

        } while (choice != 5);

        sc.close();
    }
}
