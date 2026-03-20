package org.example;

import java.util.*;

public class SingleNumber {
    public static void main(String[] args) {
        /**
         * Передается числовой массив, необходимо вернуть только уникальные числа из этого массива.
         */

        int[] array1 = new int[]{1,2,1,3,2,5};
        System.out.println(isValid(array1));
        int[] array2 = new int[]{-1,0};
        System.out.println(isValid(array2));
        int[] array3 = new int[]{1,2,3,2,3,5,-2,7};
        System.out.println(isValid(array3));
    }

    public static List<Integer> isValid(int[] numbers) {

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            if(!map.containsKey(numbers[i])) {
                map.put(numbers[i], 1);
            } else {
                map.put(numbers[i], map.get(numbers[i]) + 1);
            }
        }

        List<Integer> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> integer : map.entrySet()) {
            if (integer.getValue() == 1) {
                list.add(integer.getKey());
            }
        }
        return list;
    }
}
