package J01_Arrays;

import java.util.ArrayList;
import java.util.Collections;

public class A21_LeadersInArray {

    public static void main(String[] args) {

        int[] arr = {16, 17, 4, 3, 5, 2};

        ArrayList<Integer> leaders = leadersInArray(arr);

        System.out.println(leaders);
    }

    public static ArrayList<Integer> leadersInArray(int[] arr) {

        ArrayList<Integer> leaders = new ArrayList<>();

        int maxRight = Integer.MIN_VALUE;

        for (int i = arr.length - 1; i >= 0; i--) {

            if (arr[i] > maxRight) {

                maxRight = arr[i];
                leaders.add(maxRight);
            }

        }

        Collections.reverse(leaders);
        return leaders;
    }
}
