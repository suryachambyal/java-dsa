package J01_Arrays;

import java.util.HashMap;
import java.util.Map;

public class A14_FrequencyOfElements {

    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 2, 1, 4};

        frequencyOfElements(arr);
    }

    public static void frequencyOfElements(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}