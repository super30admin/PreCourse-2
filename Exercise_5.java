// Time Complexity: O(n log n) on average and O(n^2) in the worst case.
// Space Complexity: O(n) because the explicit stack stores subarray ranges.
import java.util.Stack;

class IterativeQuickSort { 
    void swap(int arr[], int i, int j) 
    { 
        // Swap by XOR without using a third variable.
        if (i != j)
        {
            arr[i] = arr[i] ^ arr[j];
            arr[j] = arr[i] ^ arr[j];
            arr[i] = arr[i] ^ arr[j];
        }
    } 
  
    /* This function is same in both iterative and 
       recursive*/
    int partition(int arr[], int l, int h) 
    { 
        // Use the last element as the pivot.
        int pivot = arr[h];
        int i = l - 1;

        // Move elements smaller than or equal to pivot left.
        for (int j = l; j < h; j++)
        {
            if (arr[j] <= pivot)
            {
                i++;
                swap(arr, i, j);
            }
        }

        // Place the pivot in its final sorted position.
        swap(arr, i + 1, h);
        return i + 1;
    } 
  
    // Sorts arr[l..h] using iterative QuickSort 
    void QuickSort(int arr[], int l, int h) 
    { 
        // Empty or invalid ranges do not need sorting.
        if (l >= h)
            return;

        // Explicit stack replaces recursive function calls.
        Stack<Integer> stack = new Stack<>();

        // Push the initial range.
        stack.push(l);
        stack.push(h);

        while (!stack.isEmpty())
        {
            // Pop the right and left boundaries.
            h = stack.pop();
            l = stack.pop();

            int pivotIndex = partition(arr, l, h);

            // Push left subarray if it contains at least two elements.
            if (pivotIndex - 1 > l)
            {
                stack.push(l);
                stack.push(pivotIndex - 1);
            }

            // Push right subarray if it contains at least two elements.
            if (pivotIndex + 1 < h)
            {
                stack.push(pivotIndex + 1);
                stack.push(h);
            }
        }
    } 
  
    // A utility function to print contents of arr 
    void printArr(int arr[], int n) 
    { 
        int i; 
        for (i = 0; i < n; ++i) 
            System.out.print(arr[i] + " "); 
    } 
  
    // Driver code to test above 
    public static void main(String args[]) 
    { 
        IterativeQuickSort ob = new IterativeQuickSort(); 
        int arr[] = { 4, 3, 5, 2, 1, 3, 2, 3 }; 
        ob.QuickSort(arr, 0, arr.length - 1); 
        ob.printArr(arr, arr.length); 
    } 
} 