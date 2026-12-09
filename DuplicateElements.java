
import java.util.Scanner;

class DuplicateElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Duplicate elements:");

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }

            if (count == 0) {
                for (int j = i + 1; j < n; j++) {
                    if (a[i] == a[j]) {
                        System.out.println(a[i]);
                        break;
                    }
                }
            }
        }

        sc.close();
    }
}

// Time Complexity: O(n^2)
// Space Complexity: O(n)

