package Java_self_study;
import java.util.Arrays;

public class SearchSortDemo {
    public static void main(String[] args) {
        int[] arr = {50, 20, 40, 10, 30};

        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        int index = Arrays.binarySearch(arr, 30);
        System.out.println("Element 30 found at index: " + index);
    }
}
