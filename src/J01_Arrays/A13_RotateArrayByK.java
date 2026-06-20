package J01_Arrays;

import java.util.Arrays;

public class A13_RotateArrayByK {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        rotateArrayByK(arr, k);

        System.out.println(Arrays.toString(arr));
    }

    public static void rotateArrayByK(int[] arr, int k) {

        k = k % arr.length;

        // Reverse the entire array
        reverse(arr, 0, arr.length - 1);

        // Reverse the first k elements
        reverse(arr, 0, k - 1);

        // Reverse the remaining elements
        reverse(arr, k, arr.length - 1);
    }

    public static void reverse(int[] arr, int left, int right) {

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}