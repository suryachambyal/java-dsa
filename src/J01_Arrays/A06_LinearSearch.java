package J01_Arrays;

public class A06_LinearSearch {

    public static void main(String[] args) {

        int[] arr = {25, 47, 15, 49, 63, 54, 89};

        int target = 63;

        int index = linearSearch(arr, target);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }

    }

    public static int linearSearch(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;

    }

}
