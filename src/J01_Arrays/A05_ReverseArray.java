package J01_Arrays;

import java.util.Arrays;

public class A05_ReverseArray {

    public static void main(String[] args) {

        int[] arr = {8, 1, 2, 6, 5, 7, 5};

        reverseArray(arr);

        System.out.println("Reversed Array: " + Arrays.toString(arr));
    }

    public static void reverseArray(int[] arr) {

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}