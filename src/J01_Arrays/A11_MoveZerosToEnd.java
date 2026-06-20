package J01_Arrays;

import java.util.Arrays;

public class A11_MoveZerosToEnd {

    public static void main(String[] args) {

        int[] arr = {0, 2, 0, 4, 7};

        moveZeroesToEnd(arr);

        System.out.println(Arrays.toString(arr));
    }

    public static void moveZeroesToEnd(int[] arr) {

        int j = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                j++;
            }
        }
    }
}