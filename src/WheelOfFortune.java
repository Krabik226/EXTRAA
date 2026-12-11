import java.util.Random;
import java.util.Scanner;

public class WheelOfFortune {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] words = {"JAVA", "COMPUTER", "KEYBOARD", "PROGRAM", "ARRAY", "LOOP"};
        String word = words[rand.nextInt(words.length)];

        boolean[] revealed = new boolean[word.length()];
        boolean[] used = new boolean[26];
        int score = 0;
        int wrong = 0;
        int found = 0;

        while (wrong < 6 && found < word.length()) {
            System.out.print("\nWord: ");
            for (int i = 0; i < word.length(); i++) {
                if (revealed[i]) {
                    System.out.print(word.charAt(i) + " ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
            System.out.println("Score: " + score + "  Attempts left: " + (6 - wrong));
            System.out.print("Guess: ");
            String input = sc.nextLine().trim().toUpperCase();

            if (input.length() != 1 || input.charAt(0) < 'A' || input.charAt(0) > 'Z') {
                System.out.println("Invalid. Enter one letter A-Z.");
                continue;
            }

            char letter = input.charAt(0);
            if (used[letter - 'A']) {
                System.out.println("You already guessed " + letter + ".");
                continue;
            }
            used[letter - 'A'] = true;

            int count = 0;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == letter) {
                    revealed[i] = true;
                    count++;
                }
            }

            if (count > 0) {
                score += count * 10;
                found += count;
                System.out.println("Correct! +" + (count * 10) + " points");
            } else {
                wrong++;
                System.out.println("Wrong letter.");
            }
        }

        if (found == word.length()) {
            System.out.println("\nYou win!");
        } else {
            System.out.println("\nYou lose!");
        }
        System.out.println("Word: " + word);
        System.out.println("Score: " + score);
    }
}
}