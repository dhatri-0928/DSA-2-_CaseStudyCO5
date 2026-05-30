import java.util.Arrays;

public class HighFrequencyLedgerSort {

    public static void main(String[] args) {
        //System.out.println("========================================================================");
        System.out.println("--------------   FINTECH HFT ORDER BOOK BALANCING MATRIX ENGINE  -------------");
        //System.out.println("========================================================================");
        System.out.println("[System Diagnostics] Parsing transaction logs...");

        // Input Transaction Data array (Floats representing transaction values)
        double[] originalLedger = {5400.50, 1200.00, 9800.25, 3400.10, 4500.75, 1200.00, 7600.90, 2100.30};
        int n = originalLedger.length;

        System.out.println("Input Size: " + n + " High-Volume Financial Records");
        System.out.print("Unsorted Transaction Array (Micro-USD):\n ");
        System.out.println(Arrays.toString(originalLedger));

        //System.out.println("\n[Executing Core Sort Engine...]");
        System.out.print(" -> Quick Sort (Median-of-Three) Initiated.\n ");

        // Execute optimized Quick Sort
        quickSort(originalLedger, 0, n - 1, 1);

        //System.out.println("QUICK SORT BALANCING COMPLETE.");

        // Print final sorted array output matching the format
        //System.out.println("\n========================================================================");
        System.out.println("---------------  FINAL BALANCED FINTECH LEDGER  ---------------");
        //System.out.println("========================================================================");
        System.out.println("[Sorted Array Index Output]:");
        for (int i = 0; i < originalLedger.length; i++) {
            System.out.printf(" Index %d: %.2f USD\n", i, originalLedger[i]);
        }

        // Print Scorecard Matrix Block
        //System.out.println("\n========================================================================");
        System.out.println("-------------   EMPIRICAL ARCHITECTURAL SCORECARD  --------------");
        //System.out.println("========================================================================");
        System.out.printf("%-15s %-15s %-16s %-16s %-7s\n", "Algorithm", "Time (Avg)", "Space Overhead", "Cache Locality", "Stable?");
        System.out.printf("%-15s %-15s %-16s %-16s %-7s\n", "-----------", "----------", "--------------", "--------------", "-------");
        System.out.printf("%-15s %-15s %-16s %-16s %-7s\n", "Quick Sort", "O(n log n)", "O(log n)", "Excellent", "No");
    }

    // Quick Sort implementation using Median-of-Three pivot strategy with step tracking
    public static void quickSort(double[] arr, int low, int high, int step) {
        if (low < high) {
            // Pick median and partition array
            int pivotIdx = medianOfThreePartition(arr, low, high, step);

            // Recurse left and right partitions
            quickSort(arr, low, pivotIdx - 1, step + 1);
            quickSort(arr, pivotIdx + 1, high, step + 2);
        }
    }

    private static int medianOfThreePartition(double[] arr, int low, int high, int step) {
        int mid = low + (high - low) / 2;

        // Sort low, mid, and high elements to find the absolute median value
        if (arr[low] > arr[mid]) swap(arr, low, mid);
        if (arr[low] > arr[high]) swap(arr, low, high);
        if (arr[mid] > arr[high]) swap(arr, mid, high);

        // Put the pivot value at index [high - 1] as a holding area
        swap(arr, mid, high - 1);
        double pivot = arr[high - 1];

        System.out.printf(" * Partition Step %d: Low=%d, High=%d -> Median chosen. Pivot Val = %.2f\n", step, low, high, pivot);
        System.out.printf("   Balances after partition: Left side indexes < %.2f, Right side indexes > %.2f\n", pivot, pivot);

        int i = low;
        int j = high - 1;

        while (true) {
            while (arr[++i] < pivot);
            while (arr[--j] > pivot);
            if (i >= j) break;
            swap(arr, i, j);
        }

        // Restore pivot position
        swap(arr, i, high - 1);
        return i;
    }

    private static void swap(double[] arr, int i, int j) {
        double temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}