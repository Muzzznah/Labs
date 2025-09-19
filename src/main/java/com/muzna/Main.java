package com.muzna;

import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final String[] words = {"write", "that", "program", "java", "random", "words", "array", "object", "variable"};
    private static final String[] animals = {"tiger", "elephant", "giraffe", "kangaroo", "dolphin", "panda", "leopard", "zebra", "rhino"};
    private static final String[] countries = {"canada", "pakistan", "brazil", "germany", "japan", "turkiye", "egypt", "france", "mexico"};

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running){
            switch (menu(input)){
                case 1 -> playHangman("Programming Words", words, input);
                case 2 -> playHangman("Animals Names", animals, input);
                case 3 -> playHangman("Countries", countries, input);
                case 4 -> {
                        running = false;
                        System.out.println("Thank You For Playing!");
                }
                default -> System.out.println("Invalid input. Please try again!");
            }

        }





    }

    private  static int menu(Scanner sc){
        System.out.println();
        System.out.println("==== Word Guess - Topic Menu ====");
        System.out.println("1) Programming Words\n" +
                "2) Animals\n " +
                "3) Countries\n" +
                "4) Exit\n" +
                "Choose a topic (1-4): ");
        String raw = sc.nextLine().trim();
        try{
            return Integer.parseInt(raw);
        }catch (NumberFormatException e){
            return -1;
        }
    }

    private static void playHangman(String topisName, String[] words, Scanner input){
        System.out.println("\n--- " + topisName + " ---");
        boolean stayInTopic = true;
        while (stayInTopic){
            String word = words[new Random().nextInt(words.length)];
            char[] hidden = new char[word.length()];

            for (int i = 0; i < hidden.length; i++) hidden[i] = '*';

            boolean[] guessed = new boolean[26];
            int misses = 0;

            while (new String(hidden).contains("*")){
                System.out.println("(Guess) Enter a letter in word: " + new String(hidden) + " > ");
                String token = safeNextToken(input);
                if (token.isEmpty()){
                    System.out.println("Please enter a letter (a-z) ");
                    continue;
                }

                char guess = Character.toLowerCase(token.charAt(0));
                if (guess < 'a' || guess > 'z'){
                    System.out.println("Only letters a-z are allowed.");
                    continue;
                }

                int idx = guess - 'a';
                if (guessed[idx]){
                    System.out.println(guess + " is already guessed");
                    continue;
                }

                guessed[idx] = true;

                boolean correctThisTurn = false;
                for (int i = 0; i <word.length(); i++){
                    if (word.charAt(i) == guess){
                        hidden[i] = guess;
                        correctThisTurn = true;
                    }
                }

                if (!correctThisTurn){
                    System.out.println(guess + " is not in the word");
                    misses++;
                }

            }

            System.out.println("The word is " + word + ". You missed " + misses + "time(s).");
            char resp = safeNextToken(input).toLowerCase().charAt(0);
            if (resp == 'y'){
                continue;
            } else if (resp == 'm') {
                stayInTopic = false;
            }else {
                System.out.println("Thank You For Playing!");
                System.exit(0);
            }

        }
    }

    private static String safeNextToken(Scanner sc){
        String token = sc.nextLine().trim();
        while (token.isEmpty()){
            token = sc.nextLine().trim();
        }
        return token;
    }

}