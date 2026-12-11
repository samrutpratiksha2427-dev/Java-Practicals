
import java.util.Scanner;

// Step 1: Create Interface
interface ElectricityBill {
    double calculateBill(int units);
}

// Step 2: Create Domestic class
class Domestic implements ElectricityBill {
    public double calculateBill(int units) {
        return units * 5;
    }
}

// Step 3: Create Commercial class
class Commercial implements ElectricityBill {
    public double calculateBill(int units) {
        return units * 8;
    }
}

// Step 4: Create Custom Exception
class InvalidUnitException extends Exception {
    InvalidUnitException(String message) {
        super(message);
    }
}

// Step 5: Main class
public class practical7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Display customer categories
            System.out.println("1. Domestic");
            System.out.println("2. Commercial");

            // Accept customer type
            System.out.print("Enter customer type (1 or 2): ");
            int choice = sc.nextInt();

            // Accept electricity units
            System.out.print("Enter electricity units: ");
            int units = sc.nextInt();

            // Check whether units are valid
            if (units < 0) {
                throw new InvalidUnitException("Units cannot be negative!");
            }

            // Interface reference
            ElectricityBill bill;

            if (choice == 1) {
                bill = new Domestic();
                System.out.println("Customer Type: Domestic");
            }
            else if (choice == 2) {
                bill = new Commercial();
                System.out.println("Customer Type: Commercial");
            }
            else {
                System.out.println("Invalid customer type!");
                return;
            }

            // Calculate bill using interface reference
            double amount = bill.calculateBill(units);

            // Display output
            System.out.println("Electricity Units: " + units);
            System.out.println("Total Bill: Rs. " + amount);

        }
        catch (InvalidUnitException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}
