import java.util.Scanner;

public class quick_sort {

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void quick(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int pivot = arr[start]; // pivot value
        int i = start;
        int j = end;

        while (i < j) {
            // Move i right until you find an element greater than pivot
            while (i <= end && arr[i] <= pivot) {
                i++;
            }

            // Move j left until you find an element less than or equal to pivot
            while (arr[j] > pivot) {
                j--;
            }

            // If i < j, swap them
            if (i < j) {
                swap(arr, i, j);
            }
        }

        // Place pivot in correct position
        swap(arr, start, j);

        // Recursively sort left and right partitions
        quick(arr, start, j - 1);
        quick(arr, j + 1, end);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.printf("Enter %d elements separated by spaces:\n", n);
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Original array:");
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();

        quick(arr, 0, n - 1);

        System.out.println("Sorted array:");
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
