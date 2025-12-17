public class BubbleSort {

    public static SortResult sort(int[] arr) {
        int n = arr.length;
        int comparisons = 0;
        int swaps = 0;
        boolean swapped;

        long startTime = System.nanoTime();

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                comparisons++;

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }

            // Optimization for best case
            if (!swapped)
                break;
        }

        long endTime = System.nanoTime();

        return new SortResult(comparisons, swaps, endTime - startTime);
    }
}
