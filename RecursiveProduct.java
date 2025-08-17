package recursion;

import java.util.Scanner;

public class RecursiveProduct {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Please enter five numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        long product = calculateRecursiveProduct(numbers, 0);
        System.out.println("The product of your entry is: " + product);

        scanner.close();
    }

    /**
     * Using recursion, returns the product of numbers in an array.
     *
     * @param arr The array of integers.
     * @param index The starting index.
     * @return The resulting product from the current index to the end of the array.
     */
    public static long calculateRecursiveProduct(int[] arr, int index) {
        // Base case: If the index reaches the end of the array, return 1.
        if (index == arr.length) {
            return 1;
        } else {
            // Recursive case: Multiply the current number by the product of the rest of the array.
            return (long) arr[index] * calculateRecursiveProduct(arr, index + 1);
        }
	}
}
