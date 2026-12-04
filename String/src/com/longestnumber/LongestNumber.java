package com.longestnumber;

public class LongestNumber {



    public static void main(String[] args) {

        String str = "Java programming is interesting";

        String[] words = str.split(" ");

        String longestWord = "";
        int maxLength = 0;

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() > maxLength) {

                maxLength = words[i].length();
                longestWord = words[i];
            }
        }

        System.out.println("Longest word: " + longestWord);
        System.out.println("Length: " + maxLength);
    }
}


