package com.muzna;

import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final String[] words = {"write", "that", "program", "java", "random", "words", "array", "object", "variable"};

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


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
                }else {
                    for (int i = 0; i < word.length(); i++){
                        if (word.charAt(i) == guess){
                            hiddenWord[i] = guess;
                            correctGuess = true;
                        }
                    }
                }
                alp[num] = true;

                if (!correctGuess){
                    System.out.println(guess + " is not in the word");
                    misses++;
                }
            }

            System.out.println("The word is " + word + ". You missed " + misses + " time(s).");
            System.out.println("Do you want to guess another word? Enter y or n> ");
            char response = input.next().toLowerCase().charAt(0);

            if (response != 'y'){
                break;
            }

        }

        input.close();
        System.out.println("Thank you for playing!");


    }
}