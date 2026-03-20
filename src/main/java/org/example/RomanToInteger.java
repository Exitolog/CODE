package org.example;

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {
    public static void main(String[] args) {

        /**
         * На вход передается строка, состоящая из римских цифр. Возвращать необходимо арабское число.
         */

        String twentyOne = "XXI";
        String fourteen = "XIV";
        String a = "CLXXIV";
        String b = "LVIII";
        String c = "MCMXCIV";

        System.out.println(convertToInteger(twentyOne));
        System.out.println(convertToInteger(fourteen));
        System.out.println(convertToInteger(a));
        System.out.println(convertToInteger(b));
        System.out.println(convertToInteger(c));
    }

    public static int convertToInteger(String roman) {
        Map<String, Integer> map = new HashMap<>();
        map.put("I", 1);
        map.put("V", 5);
        map.put("X", 10);
        map.put("L", 50);
        map.put("C", 100);
        map.put("D", 500);
        map.put("M", 1000);

        int sum = 0;
        String[] array = roman.split("");
        int temp = 0;
        int oldTemp = 0;
        for (int i = 0; i < array.length; i++) {

            if(i >= 1) {
                oldTemp = temp;
            }
            temp = map.get(array[i]);

            if(temp > oldTemp) {
                sum += (temp - oldTemp - oldTemp);
            } else {
                sum+=temp;
            }
        }
        return sum;
    }
}
