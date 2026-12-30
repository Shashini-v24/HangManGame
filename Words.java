package hangman;
import java.util.Random;

public class Words {
	String[] wordList= {"RESEARCH", "INTERNAL", "CODE", "PROGRAM", "SPEAK", "VARIABLE" , "METHOD"};
	Random randomWord = new Random();
	
	public String getWord() {
		int randomIndex = randomWord.nextInt(wordList.length);
		return wordList[randomIndex];
	}
}
