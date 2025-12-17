public class Main {

    public static void main(String[] args) {

        int size = 1000;

        testCase("Best Case (Sorted)", Analyzer.generateSortedArray(size));
        testCase("Average Case (Random)", Analyzer.generateRandomArray(size));
        testCase("Worst Case (Reverse)", Analyzer.generateReverseArray(size));
    }

    static void testCase(String name, int[] arr) {
        SortResult result = BubbleSort.sort(arr);

        System.out.println(name);
        System.out.println("Comparisons: " + result.comparisons);
        System.out.println("Swaps: " + result.swaps);
        System.out.println("Time (ns): " + result.time);
        System.out.println("-------------------------");
    }
}
