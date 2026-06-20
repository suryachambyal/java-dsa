package J01_Arrays;

public class A08_SecondLargestElement {

    public static void main(String[] args) {

        int[] arr = {12, 35, 1, 10, 34, 1};

        int secondLargest = secondLargest(arr);

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest element found.");
        } else {
            System.out.println("Second largest element is: " + secondLargest);
        }


    }

    public static int secondLargest(int[] arr) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;   // update second largest before largest changes
                largest = arr[i];   // new largest
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];   // new second largest
            }
        }
        return secondLargest;
    }
}
