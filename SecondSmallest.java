
import java.util.Scanner;

class SecondSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int min = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (a[i] < min) {
                second = min;
                min = a[i];
            } else if (a[i] < second && a[i] != min) {
                second = a[i];
            }
        }

        if (second == Integer.MAX_VALUE) {
            System.out.println("Second smallest does not exist");
        } else {
            System.out.println("Second smallest = " + second);
        }

        sc.close();
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)
