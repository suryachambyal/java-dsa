package J01_Arrays;

import java.util.ArrayList;

public class A16_IntersectionOfArrays {

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {2, 2, 3, 5};

        ArrayList<Integer> intersection = intersectionOfArrays(arr1, arr2);

        System.out.println(intersection);
    }

    public static ArrayList<Integer> intersectionOfArrays(int[] arr1, int[] arr2) {

        int i = 0;
        int j = 0;

        ArrayList<Integer> intersection = new ArrayList<>();

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                i++;

            } else if (arr1[i] > arr2[j]) {
                j++;

            } else {

                if (intersection.isEmpty() || intersection.get(intersection.size() - 1) != arr1[i]) {
                    intersection.add(arr1[i]);
                }

                i++;
                j++;
            }
        }

        return intersection;
    }
}