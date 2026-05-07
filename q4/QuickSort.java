import java.util.Arrays;

// public class QuickSort {
// public static void main(String[] args) {
// int[] arr = { 10, 7, 8, 9, 1, 5 };
// System.out.println("Original Array: " + Arrays.toString(arr));

// quickSort(arr, 0, arr.length - 1);

// System.out.println("Sorted Array: " + Arrays.toString(arr));
// }

// public static void quickSort(int[] arr, int start, int end) {
// if (start < end) {
// int pi = partition(arr, start, end);
// quickSort(arr, start, pi - 1); // left side
// quickSort(arr, pi + 1, end); // right side
// }
// }

// private static int partition(int[] arr, int start, int end) {
// int pivot = arr[end]; // last element as pivot
// int i = start - 1;

// for (int j = start; j < end; j++) {
// if (arr[j] < pivot) {
// i++;
// // swap arr[i] and arr[j]
// int temp = arr[i];
// arr[i] = arr[j];
// arr[j] = temp;
// }
// }

// // place pivot at correct position
// int temp = arr[i + 1];
// arr[i + 1] = arr[end];
// arr[end] = temp;

// return i + 1;
// }
// }

public class QuickSort {
  public static void main(String[] args) {
    int arr[] = { 10, 7, 8, 9, 1, 5 };

    System.out.println("Given Arrays :" + Arrays.toString(arr));

    quickSort(arr, 0, arr.length - 1);

    System.out.println("Sorted Arrays :" + Arrays.toString(arr));

  }

  public static void quickSort(int[] arr, int str, int end) {
    if (str < end) {
      int povit = partition(arr, str, end);
      quickSort(arr, str, povit - 1); // left arrays
      quickSort(arr, str + 1, end);
    }

  }

  public static int partition(int[] arr, int str, int end) {
    int pivot = arr[end]; // last element as pivot
    int idx = str - 1;

    for (int j = str; j < end; j++) {
      if (arr[j] < pivot) {
        idx++;
        int temp = arr[idx];
        arr[idx] = arr[j];
        arr[j] = temp;
      }
    }

    // place pivot correct position
    idx++;
    int temp = arr[idx];
    arr[idx] = arr[end];
    arr[end] = temp;

    return idx;

  }

}