package J01_Arrays;

public class A04_SmallestElement {

    public static void main(String[] args) {

        int[] arr = {18, 41, 12, 26, 35, 78, 59};

        int min = arr[0];

        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }

        System.out.println("The smallest element is: " + min);
    }
}
