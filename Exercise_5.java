import java.util.Stack;

// Time Complexity: O(n log n) on average and O(n^2) in the worst case.
// Space Complexity: O(n) in the worst case, as we use a stack.

// Approach: Use a stack to store the starting and ending indices of
// each portion of the array. Select the last element as the pivot and
// partition the array. Push the left and right portions onto the stack
// and repeat until the stack becomes empty.

class IterativeQuickSort {
    void swap(int arr[], int i, int j) {
        if (i != j) {
            arr[i] = arr[i] ^ arr[j];
            arr[j] = arr[i] ^ arr[j];
            arr[i] = arr[i] ^ arr[j];
        }
    }

    int partition(int arr[], int l, int h) {
        int pivot = arr[h];
        int i = l;

        for (int j = l; j < h; j++) {
            if (arr[j] < pivot) {
                swap(arr, i, j);
                i++;
            }
        }

        swap(arr, i, h);
        return i;
    }

    void QuickSort(int arr[], int l, int h) {
        if (l >= h) {
            return;
        }

        Stack<Integer> stack = new Stack<>();

        stack.push(l);
        stack.push(h);

        while (!stack.isEmpty()) {
            h = stack.pop();
            l = stack.pop();

            int pivotIndex = partition(arr, l, h);

            if (l < pivotIndex - 1) {
                stack.push(l);
                stack.push(pivotIndex - 1);
            }

            if (pivotIndex + 1 < h) {
                stack.push(pivotIndex + 1);
                stack.push(h);
            }
        }
    }

    void printArr(int arr[], int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String args[]) {
        IterativeQuickSort ob = new IterativeQuickSort();

        int arr[] = {4, 3, 5, 2, 1, 3, 2, 3};

        ob.QuickSort(arr, 0, arr.length - 1);
        ob.printArr(arr, arr.length);
    }
}
