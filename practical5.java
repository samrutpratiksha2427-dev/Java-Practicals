
import java.util.Scanner;

public class practical5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Accept first String
        System.out.println("Enter first String:");
        String s1 = sc.nextLine();

        // Display length
        System.out.println("Length of String: " + s1.length());

        // Convert to uppercase
        System.out.println("Uppercase: " + s1.toUpperCase());

        // Convert to lowercase
        System.out.println("Lowercase: " + s1.toLowerCase());

        // Display character at specified position
        System.out.println("Enter position:");
        int pos = sc.nextInt();

        System.out.println("Character at position " + pos + ": " + s1.charAt(pos));

        sc.nextLine();

        // Accept second String
        System.out.println("Enter second String:");
        String s2 = sc.nextLine();

        // Compare two Strings
        if(s1.equals(s2)) {
            System.out.println("Both Strings are equal");
        }
        else {
            System.out.println("Both Strings are not equal");
        }

        // Extract substring
        System.out.println("Enter starting position:");
        int start = sc.nextInt();

        System.out.println("Enter ending position:");
        int end = sc.nextInt();

        System.out.println("Substring: " + s1.substring(start, end));

        // Boxing
        System.out.println("Enter an integer:");
        int num = sc.nextInt();

        Integer obj = Integer.valueOf(num);

        System.out.println("After Boxing: " + obj);

        // Unboxing
        int n = obj.intValue();

        System.out.println("After Unboxing: " + n);

        sc.close();
    }
}
