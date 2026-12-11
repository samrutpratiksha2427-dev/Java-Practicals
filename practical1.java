import java.util.Scanner;

public class practical1 {

    public static void main(String[] args) {

        int choice;
        String ans = "yes";
        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Enter first no: ");
            int a = sc.nextInt();

            System.out.print("Enter second no: ");
            int b = sc.nextInt();

            System.out.println("Enter choice:");
            System.out.println("1. Addition");
            System.out.println("2. Substraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("0. Exit");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Addition: " + (a + b));
                    break;

                case 2:
                    System.out.println("Substraction: " + (a - b));
                    break;

                case 3:
                    System.out.println("Multiplication: " + (a * b));
                    break;

                case 4:
                    System.out.println("Division: " + (a / b));
                    break;

                case 5:
                    System.out.println("Modulus: " + (a % b));
                    break;

                default:
                    System.out.println("Invalid choice");
            }
            System.out.print("Do you want to continue? (yes/no): ");
ans = sc.next();

        } while (ans.equals("yes"));

        System.out.println("Program ended...");

    }
}