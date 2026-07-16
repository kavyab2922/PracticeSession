import java.util.Arrays;

public class InsertionSort {

    static void insertion(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = i + 1; j > 0; j--) {

                int start = j - 1;
                int end = j;

                if (arr[start] > arr[end]) {

                    int temp = arr[start];
                    arr[start] = arr[end];
                    arr[end] = temp;

                } else {
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {

        int[] arr = {2, 6, 8, 94, 1};

        insertion(arr);

        System.out.println(Arrays.toString(arr));
    }
}