package hangman;

import java.util.Scanner;
import java.util.Random;


public class HangMan {
	
//	public static final String ANSI_RESET = "\u001B[0m";
//	
//	public static final String ANSI_BLACK = "\u001B[30m";
//	public static final String ANSI_RED = "\u001B[31m";
//	public static final String ANSI_GREEN = "\u001B[32m";
//	public static final String ANSI_YELLOW = "\u001B[33m";
//	public static final String ANSI_BLUE = "\u001B[34m";
//	public static final String ANSI_PURPLE = "\u001B[35m";
//	public static final String ANSI_CYAN = "\u001B[36m";
//	public static final String ANSI_WHITE = "\u001B[37m";
//	
//	public static final String ANSI_BLACK_BACKGROUND = "\u001B[40m";
//	public static final String ANSI_RED_BACKGROUND = "\u001B[41m";
//	public static final String ANSI_GREEN_BACKGROUND = "\u001B[42m";
//	public static final String ANSI_YELLOW_BACKGROUND = "\u001B[43m";
//	public static final String ANSI_BLUE_BACKGROUND = "\u001B[44m";
//	public static final String ANSI_PURPLE_BACKGROUND = "\u001B[45m";
//	public static final String ANSI_CYAN_BACKGROUND = "\u001B[46m";
//	public static final String ANSI_WHITE_BACKGROUND = "\u001B[47m";
	
	
	public static void instructions() {
		System.out.println(Color.ANSI_RED_BACKGROUND + "\n------WELCOME TO GUESS THE WORD CHALLENGE------" + Color.ANSI_RESET );
		System.out.println(Color.ANSI_BLACK_BACKGROUND + "\n INSTRUCTIONS : " + Color.ANSI_RESET);
		System.out.println(Color.ANSI_BLUE_BACKGROUND + "\n1. Guess the hidden word by letter." + Color.ANSI_RESET);
		System.out.println(Color.ANSI_BLUE_BACKGROUND + "2. You have 6 lives to find the word." + Color.ANSI_RESET);
		System.out.println(Color.ANSI_BLUE_BACKGROUND + "3. Each wrong guess lose one life."  + Color.ANSI_RESET);
		System.out.println(Color.ANSI_BLUE_BACKGROUND + "4. Few letters are aldready revealed as hints."  + Color.ANSI_RESET);
	}
	
	
	
	public static void dashFiller(char[] playerWord) {
		for ( int i=0; i < playerWord.length; i++) {
			playerWord[i]='_';
		}
	}
	
	
	
	public static String revealingLetters(String hiddenWord, char[] playerWord) {
		
		
		String guessedLetters = "";
		
		
		int RevealingLetter;
		if(hiddenWord.length()<=4) {
			RevealingLetter = 1;
		}else {
			RevealingLetter = 2;
		}
		
		
		int revealedLetter=0;
		
		Random randomWord = new Random();
		
		while (revealedLetter<RevealingLetter) {
			int randomLetter = randomWord.nextInt(hiddenWord.length());
			
//			System.out.println("randomLetter" + randomLetter);
			
			if (playerWord[randomLetter]== '_') {
				char letter = hiddenWord.charAt(randomLetter);
//				System.out.println("letter" + letter);
				
				for ( int i=0; i < hiddenWord.length(); i++) {
					if (hiddenWord.charAt(i)==letter) {
						playerWord[i]=letter;
					}
			
				}
				
				guessedLetters += letter;
				revealedLetter++;
			}
			
		}
		return guessedLetters;
	}
	
	
	
	public static void word(char[] playerWord) {
		System.out.println("\nWord : ");
		
		for ( int i=0; i < playerWord.length; i++) {
			System.out.print(Color.ANSI_YELLOW + playerWord[i]+ " "  + Color.ANSI_RESET);
	
		}
	}
	
	
	
	public static void main(String[] args) {
		
		Scanner userInput = new Scanner(System.in);
		
//		String[] wordList= {"JAVA", "APPLE", "CODE", "PROGRAM", "ARRAY", "VARIABLE" , "METHOD"};
		Random randomWord = new Random();
//		int randomIndex = randomWord.nextInt(wordList.length);
//		System.out.println(randomIndex);
//		String hiddenWord = wordList[randomIndex];
//		System.out.println(hiddenWord);
		
//		Words Word = new Words();
//		String hiddenWord = Word.getWord();
		
		boolean playAgain =true;
		
//		char[] playerWord = new char[hiddenWord.length()];
//		for ( int i=0; i < playerWord.length; i++) {
//			System.out.print(playerWord[i] + " ");
//	
//		}
		
//		for ( int i=0; i < playerWord.length; i++) {
//			playerWord[i]='_';
//	
//		}
		
//		System.out.println(ANSI_RED_BACKGROUND + "------WELCOME TO HANGMAN GAME------" + ANSI_RESET );
//		System.out.println(ANSI_BLACK_BACKGROUND + "\n INSTRUCTIONS : " + ANSI_RESET);
//		System.out.println(ANSI_BLUE_BACKGROUND+ "\n1. Guess the hidden word by letter." + ANSI_RESET);
//		System.out.println(ANSI_BLUE_BACKGROUND + "2. You have 6 lives to find the word." + ANSI_RESET);
//		System.out.println(ANSI_BLUE_BACKGROUND + "3. Each wrong guess lose one life."  + ANSI_RESET);
//		System.out.println(ANSI_BLUE_BACKGROUND + "4. Few letters are aldready revealed as hints."  + ANSI_RESET);
		
		
		System.out.println("Enter your name: ");
		String playerName = userInput.next();
	
		Player currentPlayer = new Player(playerName);
		
		
		instructions();
		
		
		while (playAgain) {
			
			
//			Player currentPlayer = new Player(playerName);
			
			currentPlayer.resetCurrentScore();
			
			Words Word = new Words();
			String hiddenWord = Word.getWord();
			char[] playerWord = new char[hiddenWord.length()];
			
//			for ( int i=0; i < playerWord.length; i++) {
//				playerWord[i]='_';
//			}
			
			
			dashFiller(playerWord);
			
			int lives = 6;
			boolean isWon = false;
//			for ( int i=0; i < playerWord.length; i++) {
//				playerWord[i]='_';
//		
//			}
			
			
			
//			int RevealingLetter;
//			if(hiddenWord.length()<=4) {
//				RevealingLetter = 1;
//			}else {
//				RevealingLetter = 2;
//			}
//			
//			int revealedLetter=0;
//			while (revealedLetter<RevealingLetter) {
//				int randomLetter = randomWord.nextInt(hiddenWord.length());
//				
////				System.out.println("randomLetter" + randomLetter);
//				
//				if (playerWord[randomLetter]== '_') {
//					char letter = hiddenWord.charAt(randomLetter);
////					System.out.println("letter" + letter);
//					
//					for ( int i=0; i < hiddenWord.length(); i++) {
//						if (hiddenWord.charAt(i)==letter) {
//							playerWord[i]=letter;
//						}
//				
//					}
//					revealedLetter++;
//				}
//				
//			}
			
			
			
			
			
			String guessedLetters = revealingLetters(hiddenWord,playerWord);
			
			
			
			while (lives>0 && !isWon) {
				
				StickMan.stickMan(lives);
			
//				System.out.println("\nWord : ");
//				
//				for ( int i=0; i < playerWord.length; i++) {
//					System.out.print(ANSI_YELLOW + playerWord[i]+ " "  + ANSI_RESET);
//			
//				}
				
				
				word(playerWord);
				
				System.out.println("\n\nRemaining Lives : " + lives);
				
				System.out.println("\nEnter a letter : ");
				char guessedChar = userInput.next().charAt(0);
				
				char guess = Character.toUpperCase(guessedChar);
				
				if (!Character.isLetter(guess)) {
                    System.out.println(Color.ANSI_RED_BACKGROUND + "Invalid input! Please enter an alphabet." + Color.ANSI_RESET);
                    continue;
                }
				
				
				if (guessedLetters.indexOf(guess)!=-1){
					System.out.println(Color.ANSI_RED + "\nLetter " + guess + " already guessed. " + Color.ANSI_RESET);
					continue;
				}
				
				guessedLetters += guess;
				 
//				System.out.println("Guessed Letters : " +  guessedLetters);
				
				boolean found = false;
				
				for (int i=0; i<hiddenWord.length(); i++) {
					if (hiddenWord.charAt(i) == guess) {
						playerWord[i]=guess;
						found = true;
					
					}
				}
				
				if (!found) {
					lives--;
//					StickMan.stickMan(lives);
					currentPlayer.wrongGuess();
					System.out.println(Color.ANSI_RED + "Wrong letter guessed! (-10 points) " + Color.ANSI_RESET);
			
				}else {
					currentPlayer.correctGuess();
					System.out.println(Color.ANSI_GREEN + "You guessed correctly! (+20 points) " + Color.ANSI_RESET);
				}
				
				currentPlayer.message();
				
				isWon =true;
				for (int i=0; i< playerWord.length; i++) {
					if (playerWord[i] == '_') {
						isWon = false;
						break;
					}
				}
			}
			
			
			
			System.out.println("\n-------------------------------------------------------------");
			
			
			if (isWon) {
//				System.out.println(lives);
				currentPlayer.bonus(lives);
				System.out.println(Color.ANSI_GREEN + "\nCongratulations!!! You won!! \nThe word is " + hiddenWord + Color.ANSI_RESET);
			}else {
				StickMan.stickMan(lives);
				System.out.println(Color.ANSI_RED + "\nOpps! The guesses are over!! \nThe word is "+ hiddenWord + Color.ANSI_RESET);
			}
			
			currentPlayer.updateHighScore();
			currentPlayer.endingMessage();
			
			System.out.println("\nDo you want to Play again? \n1.Yes \n2.No");
			System.out.println("Enter the option : ");
			int choice = userInput.nextInt();
			if (choice==2) {
				playAgain = false;
				System.out.println("\n---------FINAL SCOREBOARD---------");
//				System.out.println("Player Name : "+ currentPlayer.name());
//				System.out.println("High Score : "+ currentPlayer.score());
//				System.out.println("Rounds Won : " + currentPlayer.gamesWon());
				currentPlayer.endingMessage();
				System.out.println("Thanks for playing! Bye!");
//				currentPlayer.endingMessage();
				
			}else {
				playAgain = true;
			}
		}
	}
	
}
