package org.example;

public class LongestPalindromic {
    public static void main(String[] args) {

        /**
         * На вход принимается строка и необходимо выдать максимальной длины символы,
         * которые будут палиндромом в этой строке.
         */

        System.out.println(getLongest("анна"));
        System.out.println(getLongest("аббд"));
        System.out.println(getLongest("babad"));
        System.out.println(getLongest("базар"));
    }

    public static String getLongest(String string) {
        String reverse = new StringBuilder(string).reverse().toString();
        String[] array = string.split("");
        String[] arrayReverse = reverse.split("");
        StringBuilder maxLongest = new StringBuilder();
        StringBuilder tempLongest = new StringBuilder();
        int maxLength = 0;
        int tempLength = 0;
        for (int i = 0; i < array.length; i++) {
            if(array[i].equals(arrayReverse[i])) {
                tempLongest.append(array[i]);
                tempLength++;
            } else if(maxLength < tempLength) {
                    maxLength = tempLength;
                    maxLongest.append(tempLongest);
                    tempLongest.delete(0, tempLength);
                    tempLength = 0;
                }
            }
        if(maxLongest.isEmpty()) {
            return tempLongest.toString();
        } else {
            return maxLongest.toString();
        }
    }
}
