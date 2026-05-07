import java.util.Arrays;

public class QuickSort {
  public static void main(String[] args) {
    int arr[] = { 20, 1, 33, 22, 5, 7, 10, 55 };
    System.out.println("Original Arrays: " + Arrays.toString(arr));
    quickSort(arr, 0, arr.length - 1);
    System.out.println("Sorted Arrays: " + Arrays.toString(arr));
  }

  public static void quickSort(int[] arr, int str, int end) {
    if (str < end) {
      int pivot = partition(arr, str, end);
      quickSort(arr, str, pivot - 1);
      quickSort(arr, pivot + 1, end);
    }
  }

  public static int partition(int[] arr, int str, int end) {
    int pivot = arr[end];
    int idx = str - 1;

    for (int j = str; j < end; j++) {
      if (arr[j] < pivot) {
        idx++;
        int temp = arr[j];
        arr[j] = arr[idx];
        arr[idx] = temp;
      }
    }

    idx++;
    int temp = arr[end];
    arr[end] = arr[idx];
    arr[idx] = temp;

    return idx;

  }
}