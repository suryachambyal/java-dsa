package J01_Arrays;

import java.util.ArrayList;

public class A17_MergeSortedArrays {

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 2, 3};
        int[] arr2 = {2, 4, 5};

        ArrayList<Integer> merge = mergeSortedArrays(arr1, arr2);

        System.out.println(merge);
    }

    public static ArrayList<Integer> mergeSortedArrays(int[] arr1, int[] arr2) {

        ArrayList<Integer> merge = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                merge.add(arr1[i]);
                i++;

            } else if (arr1[i] > arr2[j]) {
                merge.add(arr2[j]);
                j++;

            } else  {
                merge.add(arr1[i]);
                merge.add(arr2[j]);
                i++;
                j++;
            }

        }

        while (i < arr1.length) {
            merge.add(arr1[i]);
            i++;
        }

        while (j < arr2.length) {
            merge.add(arr2[j]);
            j++;
        }

        return merge;
    }
}
