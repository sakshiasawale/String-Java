package com.countwords;

public class WordsCount {


// Using Spilt

//    public static void main(String[] args) {
//
//        String str = "Java is very easy to learn";
//
//        String[] words = str.trim().split("\\s+");
//
//        System.out.println("Total words: " + words.length);
//    }
    
    // Without Using Split
    


	public static void main(String[] args) {
        String str = "Java is very easy to learn";

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) != ' ' &&
                (i == 0 || str.charAt(i - 1) == ' ')) {

                count++;
            }
        }

        System.out.println("Total words: " + count);
    }


}


