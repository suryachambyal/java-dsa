package J01_Arrays;

public class A07_CountEvenOdd {

    public static void main(String[] args) {

        int[] arr = {10, 21, 34, 45, 50};

        countEvenOdd(arr);

    }

    public static void countEvenOdd(int[] arr) {
        int evenCount = 0;
        int oddCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("Even elements: " + evenCount);
        System.out.println("Odd elements: " + oddCount);
    }
}
