package org.example;


public class Palindromic {
    public static void main(String[] args) {

       String a =  "Анна, топот и лол";
       String b = "Мама";
       String c = "гага, зуб, арбуз";
       String d = "Алла, Анна";
        System.out.println(isValid(a));
        System.out.println(isValid(b));
        System.out.println(isValid(c));
        System.out.println(isValid(d));
    }

    public static boolean isValid(String string) {

        String[] string1 = string.replaceAll("и", ",").split(",");
        for (int i = 0; i < string1.length; i++) {
            String temp = string1[i].trim().toLowerCase();
            StringBuilder builder = new StringBuilder(temp);
            StringBuilder reverseBuilder = new StringBuilder(temp).reverse();
            if(!reverseBuilder.toString().contentEquals(builder)) return false;
        }
        return true;
    }



}
