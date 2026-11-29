// Time Complexity: O(log n), where n is the number of elements in arr.
// Space Complexity: O(1), as no extra data structure is used.

// Approach: Since the array is sorted, find the middle element and compare it with x.
// If it is equal to x, return mid. If x is smaller, search in the left half,
// otherwise search in the right half. Repeat until the element is found or l > r.
// Return -1 if the element is not found.
class BinarySearch { 
    // Returns index of x if it is present in arr[l.. r], else return -1 
       int binarySearch(int arr[], int l, int r, int x) {
        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (arr[mid] == x) {
                return mid;
            } else if (arr[mid] > x) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return -1;
    }
  
    // Driver method to test above 
    public static void main(String args[]) 
    { 
        BinarySearch ob = new BinarySearch(); 
        int arr[] = { 2, 3, 4, 10, 40 }; 
        int n = arr.length; 
        int x = 10; 
        int result = ob.binarySearch(arr, 0, n - 1, x); 
        if (result == -1) 
            System.out.println("Element not present"); 
        else
            System.out.println("Element found at index " + result); 
    } 
} 
