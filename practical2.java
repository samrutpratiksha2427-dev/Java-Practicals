
import java.util.Scanner;

public class practical2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[100];
        int n, i;
        int even = 0, odd = 0;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        System.out.println("Enter array elements:");

        for(i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        for(i = 0; i < n; i++)
        {
            if(a[i] % 2 == 0)
            {
                even++;
            }
            else
            {
                odd++;
            }
        }

        System.out.println("Number of even elements = " + even);
        System.out.println("Number of odd elements = " + odd);

        sc.close();
    }
}
