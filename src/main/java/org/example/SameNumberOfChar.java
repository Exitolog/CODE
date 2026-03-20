package org.example;

import java.util.*;

/**
 * Проверяет кол-во входных символов. Если передано одинаковое кол-во символов -> true
 * Если каких-то символов меньше или больше -> false
 */
public class SameNumberOfChar {
    public static void main(String[] args) {

    String a = new String("abcabc");
        System.out.println(isValid(a));

    String b = new String("accab");
        System.out.println(isValid(b));

    String c = new String("всесимволыразные");
        System.out.println(isValid(c));
    }

    public static boolean isValid(String string) {
        HashMap<String, Integer> map = new HashMap<>();
        String[] array = string.split("");
        for (int i = 0; i < array.length; i++) {
            if(map.get(array[i]) != null) {
               map.put(array[i], map.get(array[i])+1);
            } else {
                map.put(array[i], 1);
            }
        }
        Collection<Integer> list = map.values();
        return list.stream().allMatch(integer -> integer == list.toArray()[0]);
    }
}
