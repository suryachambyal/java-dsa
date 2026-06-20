package J01_Arrays;

public class A02_AverageOfArray {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        double avg = (double) sum / arr.length;

        System.out.println("The average of the Array is: " + avg);
    }
}