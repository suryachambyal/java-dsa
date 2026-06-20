package J01_Arrays;

public class A01_SumOfArray {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        System.out.println("The sum of the Array is: " + sum);
    }
}