package J01_Arrays;

public class A03_LargestElement {

    public static void main(String[] args) {

        int[] arr = {18, 41, 12, 26, 35, 78, 59};

        int max = arr[0];

        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        System.out.println("The largest element is: " + max);
    }
}