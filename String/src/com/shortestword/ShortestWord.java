package com.shortestword;

public class ShortestWord {


    public static void main(String[] args) {

        String str = "Java is very easy to learn";

        String[] words = str.split(" ");

        String shortestWord = "";
        int minLength = str.length();

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() < minLength) {

                minLength = words[i].length();
                shortestWord = words[i];
            }
        }

        System.out.println("Shortest word: " + shortestWord);
        System.out.println("Length: " + minLength);
    }
}


