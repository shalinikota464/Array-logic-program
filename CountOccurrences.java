
import java.util.Scanner;

class CountOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter number to count: ");
        int key = sc.nextInt();

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] == key) {
                count++;
            }
        }

        System.out.println("Occurrences = " + count);

        sc.close();
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)

