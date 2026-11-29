// Time Complexity: O(n log n) on average and O(n^2) in the worst case.
// Space Complexity: O(log n) on average and O(n) in the worst case
// due to the recursive call stack.

// Approach: Select the last element as the pivot and iterate over the array,
// moving all smaller elements to the left of the pivot. Place the pivot at
// its correct position and recursively sort the left and right portions
// until each portion contains at most one element.

class QuickSort {
    void swap(int arr[], int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    int partition(int arr[], int low, int high) {
        int pivot = arr[high];
        int i = low;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                swap(arr, i, j);
                i++;
            }
        }

        swap(arr, i, high);
        return i;
    }

    void sort(int arr[], int low, int high) {
        if (low >= high) {
            return;
        }

        int pivotIndex = partition(arr, low, high);

        sort(arr, low, pivotIndex - 1);
        sort(arr, pivotIndex + 1, high);
    }

    static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = {10, 7, 8, 9, 1, 5};
        int n = arr.length;

        QuickSort ob = new QuickSort();
        ob.sort(arr, 0, n - 1);

        System.out.println("sorted array");
        printArray(arr);
    }
}
