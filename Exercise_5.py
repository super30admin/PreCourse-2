# Python program for implementation of Quicksort

# This function is same in both iterative and recursive
def partition(arr, l, h):
  pivot = arr[h]
  i = l - 1  # Index of smaller element

  for j in range(l, h):
      # If current element is smaller than or equal to pivot
      if arr[j] <= pivot:
          i += 1
          arr[i], arr[j] = arr[j], arr[i]

  arr[i + 1], arr[h] = arr[h], arr[i + 1]
  return i + 1


def quickSortIterative(arr, l, h):
  if l >= h:
        return

  stack = [(l, h)]

  while stack:
      low, high = stack.pop()
      p = partition(arr, low, high)

      if p - 1 > low:
          stack.append((low, p - 1))

      if p + 1 < high:
          stack.append((p + 1, high))


# Driver code to test above
if __name__ == "__main__":
    arr = [4, 3, 5, 2, 1, 3, 2, 3]
    n = len(arr)
    quickSortIterative(arr, 0, n - 1)
    print("Sorted array is:")
    for i in range(n):
        print(arr[i], end=" ")