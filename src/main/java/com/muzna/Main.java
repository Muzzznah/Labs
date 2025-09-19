package com.muzna;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] words = {"write", "that", "program", "java", "random", "words", "array", "object", "variable"};

        while (true) {
            boolean[] alp = new boolean[26];
            boolean correctGuess = false;
            String word = words[new Random().nextInt(words.length)];
            char[] hiddenWord = new char[word.length()];

            for (int i = 0; i < hiddenWord.length; i++){
                hiddenWord[i] = '*';
            }

            int misses = 0;
            while (new String(hiddenWord).contains("*")){
                System.out.println("(Guess) Enter a letter in word: " + new String(hiddenWord) + " > ");
                char guess = input.next().charAt(0);

                int num = guess - 97;

                if (alp[num] == true){
                    System.out.println(guess + " is already guessed");
                }


            }


        }


    }
}