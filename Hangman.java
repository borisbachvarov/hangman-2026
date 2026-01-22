import java.util.Arrays;
import java.util.Scanner;

public class Hangman {

    public static String[] words = {"ant", "baboon", "badger", "bat", "bear", "beaver", "camel",
    "cat", "clam", "cobra", "cougar", "coyote", "crow", "deer",
    "dog", "donkey", "duck", "eagle", "ferret", "fox", "frog", "goat",
    "goose", "hawk", "lion", "lizard", "llama", "mole", "monkey", "moose",
    "mouse", "mule", "newt", "otter", "owl", "panda", "parrot", "pigeon", 
    "python", "rabbit", "ram", "rat", "raven","rhino", "salmon", "seal",
    "shark", "sheep", "skunk", "sloth", "snake", "spider", "stork", "swan",
    "tiger", "toad", "trout", "turkey", "turtle", "weasel", "whale", "wolf",
    "wombat", "zebra"};

    public static String[] gallows = {"+---+\n" +
    "|   |\n" +
    "    |\n" +
    "    |\n" +
    "    |\n" +
    "    |\n" +
    "=========\n",

    "+---+\n" +
    "|   |\n" +
    "O   |\n" +
    "    |\n" +
    "    |\n" +
    "    |\n" +
    "=========\n",

    "+---+\n" +
    "|   |\n" +
    "O   |\n" +
    "|   |\n" +
    "    |\n" +
    "    |\n" +
    "=========\n",

    " +---+\n" +
    " |   |\n" +
    " O   |\n" +
    "/|   |\n" +
    "     |\n" +
    "     |\n" +
    " =========\n",

    " +---+\n" +
    " |   |\n" +
    " O   |\n" +
    "/|\\  |\n" + //if you were wondering, the only way to print '\' is with a trailing escape character, which also happens to be '\'
    "     |\n" +
    "     |\n" +
    " =========\n",

    " +---+\n" +
    " |   |\n" +
    " O   |\n" +
    "/|\\  |\n" +
    "/    |\n" +
    "     |\n" +
    " =========\n",

    " +---+\n" +
    " |   |\n" +
    " O   |\n" +
    "/|\\  |\n" + 
    "/ \\  |\n" +
    "     |\n" +
    " =========\n"};

    public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	
	int guessCounter = 0;
	int maxWrong = 6;
	String wrongGuess = "";

	String word = randomWord(words);
	char[] placeHolders = printPlaceholders(word);
	
	while(guessCounter < maxWrong && checkPlaceholders(placeHolders)) {
		System.out.println(new String(placeHolders));
		System.out.println(gallows[guessCounter]);
		char initialGuess = scan.next(".").charAt(0);	

		if (checkGuess(initialGuess, word)) {
			updatePlaceholders(word, initialGuess, placeHolders);
		} else {
			guessCounter++;
			wrongGuess += initialGuess;
		}

		if (Arrays.equals(placeHolders, word.toCharArray())) {
			System.out.println("Misses:" + guessCounter);
			System.out.println("Congrats!!" + word + " is the correct word!!");
			break;
		}

	}
	if (guessCounter == maxWrong) {
		System.out.println(new String(placeHolders));
		System.out.println(gallows[guessCounter]);
		System.out.println("WOMP! WOMP! TRY AGAIN YOU LOST!");
	}

    }

    public static String randomWord(String[] words) {
	int listLen = words.length;
	int randWord = (int)(Math.random() * listLen);
	return words[randWord];
    }

    public static char[] printPlaceholders(String word) {
	char[] placeholders = new char[word.length()];
	for (int i = 0; i < word.length(); i++){
		placeholders[i] = '_';
	}

	return placeholders;
    }

    public static boolean checkGuess(char guess, String word) {
   	 for (int i = 0; i < word.length(); i++) {
        	if (guess == word.charAt(i)) {
           		return true;
        	}
    	}
    	return false;
    }

    public static void updatePlaceholders(String word, char guess, char[] placeholders){
 	for (int i = 0; i < word.length(); i++) {
       		if (guess == word.charAt(i)) {
            		placeholders[i] = guess;
       		 }
    	}
    }

    public static boolean checkPlaceholders(char[] placeholders) {
	for (int i = 0; i < placeholders.length; i++) {
		if (placeholders[i] == '_') {
			return true;
		}
	}
	return false;
    }

}
