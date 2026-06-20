package J01_Arrays;

import java.util.HashSet;
import java.util.Set;

public class A20_FindDuplicateElement {

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 3, 2};

        int duplicate = findDuplicate(arr);

        System.out.println("Duplicate element: " + duplicate);
    }

    public static int findDuplicate(int[] arr) {

        Set<Integer> set = new HashSet<>();

        for (int num : arr) {

            if (set.contains(num)) {
                return num;
            }

            set.add(num);
        }

        return -1;
    }
}
