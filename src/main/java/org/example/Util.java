package org.example;

public class Util {
    public static String toTitleCase(String str) {
       str = str.toLowerCase();
       String result = "";
       boolean cap = true;
       for (int i = 0; i < str.length(); i++) {
           char c = str.charAt(i);
           if (cap) {
            result += Character.toUpperCase(c);
           } else {
               result += c;
           }
       }
       return result;
       }

}
