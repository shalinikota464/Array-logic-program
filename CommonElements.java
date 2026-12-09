
import java.util.Scanner;

class CommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        int b[] = new int[m];

        System.out.println("Enter second array elements:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        System.out.println("Common elements:");

        for (int i = 0; i < n; i++) {
            int found = 0;

            for (int j = 0; j < m; j++) {
                if (a[i] == b[j]) {
                    found = 1;
                    break;
                }
            }

            if (found == 1) {
                System.out.println(a[i]);
            }
        }

        sc.close();
    }
}

// Time Complexity: O(n * m)
// Space Complexity: O(n + m)
