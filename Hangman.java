
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Hangman {

    public static String[] words = {
        "ant", "baboon", "badger", "bat", "bear", "beaver", "camel",
        "cat", "clam", "cobra", "cougar", "coyote", "crow", "deer",
        "dog", "donkey", "duck", "eagle", "ferret", "fox", "frog", "goat",
        "goose", "hawk", "lion", "lizard", "llama", "mole", "monkey", "moose",
        "mouse", "mule", "newt", "otter", "owl", "panda", "parrot", "pigeon",
        "python", "rabbit", "ram", "rat", "raven", "rhino", "salmon", "seal",
        "shark", "sheep", "skunk", "sloth", "snake", "spider", "stork", "swan",
        "tiger", "toad", "trout", "turkey", "turtle", "weasel", "whale", "wolf",
        "wombat", "zebra"
    };

    public static String[] gallows = {
        "+---+\n|   |\n    |\n    |\n    |\n    |\n=========\n",

        "+---+\n|   |\nO   |\n    |\n    |\n    |\n=========\n",

        "+---+\n|   |\nO   |\n|   |\n    |\n    |\n=========\n",

        " +---+\n |   |\n O   |\n/|   |\n     |\n     |\n =========\n",

        " +---+\n |   |\n O   |\n/|\\  |\n     |\n     |\n =========\n",

        " +---+\n |   |\n O   |\n/|\\  |\n/    |\n     |\n =========\n",

        " +---+\n |   |\n O   |\n/|\\  |\n/ \\  |\n     |\n =========\n"
    };

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Random random = new Random();

        String randomWord = words[random.nextInt(words.length)];

        char[] hiddenWord = new char[randomWord.length()];
        Arrays.fill(hiddenWord, '_');

        int misses = 0;
        int maxMisses = 6;

        boolean found;
        boolean wordGuessed = false;

        System.out.println("Welcome to Hangman!");
        System.out.println(hiddenWord);

        while (misses < maxMisses && !wordGuessed) {

            found = false;

            System.out.print("Guess a letter: ");
            char guess = scan.next().toLowerCase().charAt(0);

            for (int i = 0; i < randomWord.length(); i++) {

                if (randomWord.charAt(i) == guess) {
                    hiddenWord[i] = guess;
                    found = true;
                }
            }

            if (!found) {

                misses++;

                System.out.println("Incorrect guess!");
                System.out.println("Misses: " + misses);

                switch (misses) {

                    case 1:
                        System.out.println(gallows[1]);
                        break;

                    case 2:
                        System.out.println(gallows[2]);
                        break;

                    case 3:
                        System.out.println(gallows[3]);
                        break;

                    case 4:
                        System.out.println(gallows[4]);
                        break;

                    case 5:
                        System.out.println(gallows[5]);
                        break;

                    case 6:
                        System.out.println(gallows[6]);
                        break;
                }
            }

            System.out.println("Word: " + String.valueOf(hiddenWord));

            if (Arrays.equals(hiddenWord, randomWord.toCharArray())) {
                wordGuessed = true;
            }
        }

        if (wordGuessed) {

            System.out.println("\nCongratulations! You guessed the word!");
            System.out.println("Correct word: " + randomWord);

        } else {

            System.out.println("\nGAME OVER!");
            System.out.println("The correct word was: " + randomWord);
        }

        scan.close();
    }
}