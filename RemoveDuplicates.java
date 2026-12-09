
import java.util.Scanner;

class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int size = n;

        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (a[i] == a[j]) {
                    for (int k = j; k < size - 1; k++) {
                        a[k] = a[k + 1];
                    }
                    size--;
                    j--;
                }
            }
        }

        System.out.println("Array after removing duplicates:");
        for (int i = 0; i < size; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}

// Time Complexity: O(n^2)
// Space Complexity: O(n)
