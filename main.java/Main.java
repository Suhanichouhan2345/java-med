import java.util.*;
public class Main {
private static int partition(int[] arr, int start, int end) {
        int pivot = arr[end];   
        int i = start - 1;      
        for (int j = start; j < end; j++) {
            if (arr[j] < pivot) {
                i++;        
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[end];
        arr[end] = temp;

        return i + 1;
    }
    private static void quickSort(int[] arr, int start, int end) {
        if (start < end) {
            int pi = partition(arr, start, end);
            quickSort(arr, start, pi - 1);
            quickSort(arr, pi + 1, end);
        }
    }

    public static void main(String[] args) {
        int[] arr = { 5, 2, 6, 4, 7, 8, 1, 3 };

        quickSort(arr, 0, arr.length - 1);

        System.out.println("Sorted Array is : ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
