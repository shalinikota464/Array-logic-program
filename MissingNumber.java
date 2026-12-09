
import java.util.Scanner;

class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int a[] = new int[n - 1];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n - 1; i++) {
            a[i] = sc.nextInt();
        }

        int total = n * (n + 1) / 2;
        int sum = 0;

        for (int i = 0; i < n - 1; i++) {
            sum = sum + a[i];
        }

        int missing = total - sum;

        System.out.println("Missing number = " + missing);

        sc.close();
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)
