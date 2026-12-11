import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String[] words = {"WINTER", "SNOWMAN", "ICICLE", "OLIVIER", "MANDARIN", "HERRING"};
        Random random = new Random();
        String secretword = words[random.nextInt(words.length)];
        boolean[] revealed = new boolean[secretword.length()];
        boolean[] guessedletters = new boolean[26];
        int attemptsleft = 6;
        int score = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wheel of Fortune");
        while (attemptsleft > 0 && !iswordrevealed(revealed)) {
            printWord(secretword, revealed);
            System.out.println("Score: "+ score + "    Attempts left: " + attemptsleft);
            System.out.print("Guess (one uppercase letter A-Z or full word): ");
            String input = scanner.nextLine().trim();
            if (input.length() > 1) {
                if (input.equals(secretword)) {
                    for (int i = 0; i < revealed.length; i++) {
                        if (!revealed[i]) {
                            revealed[i] = true;
                            score += 10;
                        }
                    }
                    break;
                } else {
                    System.out.println("Wrong word guess!");
                    attemptsleft--;
                    continue;
                }
            }
            if (input.length() != 1 || input.charAt(0) < 'A' || input.charAt(0) > 'Z') {
                System.out.println("Invalid input! Please enter a single uppercase letter (A-Z).");
                continue;
            }
            char guess = input.charAt(0);
            int letterindex = guess - 'A';
            if (guessedletters[letterindex]) {
                System.out.println("You already guessed "+ guess + "   Try another letter.");
                continue;
            }
            guessedletters[letterindex] = true;
            int newlyrevealedcount = 0;
            for (int i = 0; i < secretword.length(); i++) {
                if (secretword.charAt(i) == guess && !revealed[i]) {
                    revealed[i] = true;
                    newlyrevealedcount++;
                }
            }
            if (newlyrevealedcount > 0) {
                score += newlyrevealedcount * 10;
                System.out.println("Good job! Revealed "+ newlyrevealedcount +" letter(s)");
            } else {
                attemptsleft--;
                System.out.println("Wrong guess! No "+ guess + " in the word ");
            }
            System.out.println();
        }
        System.out.println(" ");
        if (iswordrevealed(revealed)) {
            System.out.println("Congratulations! You won!");
        } else {
            System.out.println("Game Over! You ran out of attempts ");
        }
        System.out.println("The word was: "+ secretword);
        System.out.println("Final Score: "+ score);
    }
    private static void printWord(String word, boolean[] revealed) {
        System.out.print("Word: ");
        for (int i = 0; i < word.length(); i++) {
            if (revealed[i]) {
                System.out.print(word.charAt(i)+ " ");
            } else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }
    private static boolean iswordrevealed(boolean[] revealed) {
        for (boolean b : revealed) {
            if (!b) {
                return false;
            }
        }
        return true;
    }
}
