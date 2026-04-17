import java.util.*;

/**
 * This class demonstrates sorting algorithms including Quick Sort and Merge Sort.
 * * @author Reem 
 * @version 1.0
 * @since 2024-05-20
 */
public class SortExample {

    /**
     * Entry point of the program. Initializes arrays and calls sorting methods.
     * * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        // This is unsorted array
        Integer[] array1 = new Integer[]{12, 13, 24, 10, 3, 6, 90, 70};
        int array2[] = {2, 6, 3, 5, 1};

        // Let's sort using quick sort
        System.out.println("Original array 1: " + Arrays.toString(array1));
        quickSort(array1, 0, array1.length - 1);
        
        // Verify sorted array
        System.out.println("Quick Sort Result: " + Arrays.toString(array1));

        System.out.println("\nOriginal array 2: " + Arrays.toString(array2));
        mergeSort(array2, array2.length);
        
        // Verify sorted array
        System.out.println("Merge Sort Result: " + Arrays.toString(array2));
    }

    /**
     * Sorts an array using the Quick Sort algorithm.
     * * @param arr  The array of Integers to be sorted.
     * @param low  The starting index of the partition.
     * @param high The ending index of the partition.
     */
    public static void quickSort(Integer[] arr, int low, int high) {
        // check for empty or null array
        if (arr == null || arr.length == 0) {
            return;
        }
        if (low >= high) {
            return;
        }
        
        // Get the pivot element from the middle of the list
        int middle = low + (high - low) / 2;
        int pivot = arr[middle];
        
        // make left < pivot and right > pivot
        int i = low, j = high;
        while (i <= j) {
            // Check until all values on left side array are lower than pivot
            while (arr[i] < pivot) {
                i++;
            }
            // Check until all values on left side array are greater than pivot
            while (arr[j] > pivot) {
                j--;
            }
            // Now compare values from both side of lists to see if they need swapping 
            if (i <= j) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }
        
        // Do same operation as above recursively to sort two sub arrays
        if (low < j) {
            quickSort(arr, low, j);
        }
        if (high > i) {
            quickSort(arr, i, high);
        }
    }

    /**
     * Swaps two elements in an Integer array.
     * * @param array The array containing the elements.
     * @param x     The index of the first element.
     * @param y     The index of the second element.
     */
    public static void swap(Integer array[], int x, int y) {
        int temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }

    /**
     * Sorts an array of integers using the Merge Sort algorithm.
     * * @param a the array to be sorted
     * @param n the length of the array
     */
    public static void mergeSort(int[] a, int n) {
        if (n < 2) {
            return;
        }
        int mid = n / 2;
        int[] l = new int[mid];
        int[] r = new int[n - mid];

        for (int i = 0; i < mid; i++) {
            l[i] = a[i];
        }
        for (int i = mid; i < n; i++) {
            r[i - mid] = a[i];
        }
        mergeSort(l, mid);
        mergeSort(r, n - mid);
        merge(a, l, r, mid, n - mid);
    }

    /**
     * Merges two sorted subarrays into the original array.
     * * @param a     The original array.
     * @param l     The left subarray.
     * @param r     The right subarray.
     * @param left  The index limit for the left subarray.
     * @param right The index limit for the right subarray.
     */
    public static void merge(int[] a, int[] l, int[] r, int left, int right) {
        int i = 0, j = 0, k = 0;
        while (i < left && j < right) {
            if (l[i] <= r[j]) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < left) {
            a[k++] = l[i++];
        }
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    /**
     * Utility method to check if an array is sorted.
     * * @param x The array to check.
     * @return true if sorted, false otherwise.
     */
    private static boolean isSorted(int[] x) {
        for (int i = 0; i < x.length - 1; i++) {
            if (x[i] > x[i + 1]) {
                return false;
            }
        }
        return true;
    }
}