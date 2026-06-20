package J01_Arrays;

public class A09_CheckSortedArray {

    public static void main(String[] args) {

        int[] arr = {51, 72, 83, 94, 105};

        boolean sorted = isSorted(arr);

        if(sorted) {
            System.out.println("This  is a sorted array");
        } else {
            System.out.println("This is not a sorted array");
        }


    }

    public static boolean isSorted(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }

        return true;
    }
}
