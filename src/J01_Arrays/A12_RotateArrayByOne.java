package J01_Arrays;

import java.util.Arrays;

public class A12_RotateArrayByOne {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        rotateArrayByOne(arr);

        System.out.println(Arrays.toString(arr));
    }

    public static void rotateArrayByOne(int[] arr) {

        int lastElement = arr[arr.length - 1];

        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        arr[0] = lastElement;
    }
}