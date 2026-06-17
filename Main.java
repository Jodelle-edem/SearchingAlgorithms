import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Get array size
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] arr = new int[size];

        // 2. Get array elements
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        // 3. Get target value
        System.out.print("Enter the target value to search for: ");
        int target = scanner.nextInt();

        // 4. Perform Linear Search
        int linearResult = Algorithm.linearSearch(arr, target);
        System.out.println("\n--- Linear Search Results ---");
        if (linearResult != -1) {
            System.out.println("Target found at index: " + linearResult);
        } else {
            System.out.println("Target not found.");
        }

        // 5. Perform Binary Search
        // Note: Binary search requires a sorted array.
        // We sort a copy so the original array order remains for reference.
        int[] sortedArr = arr.clone();
        int binaryResult = Algorithm.binarySearch(sortedArr, target);
        
        System.out.println("\n--- Binary Search Results (on sorted array) ---");
        System.out.println("Sorted array: " + Arrays.toString(sortedArr));
        if (binaryResult != -1) {
            System.out.println("Target found at index: " + binaryResult);
        } else {
            System.out.println("Target not found.");
        }

        scanner.close();
    }
}