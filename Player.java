package hangman;

public class Player {
	
	String name;
	int currentScore;
	int highScore;
	int gamesWon;
	
	
	Player(String name){
		this.name = name;
		this.currentScore = 0;
		this.highScore = 0;
		this.gamesWon=0;
	}
	
	public void message() {
		System.out.println("-------------------------------------");
		System.out.println("Score : " + currentScore);
		System.out.println("-------------------------------------");
	}
	
	String name() {
		return name;
	}
	
	int currentScore() {
		return currentScore;
	}
	
	int highScore() {
		return highScore;
	}
	
	int gamesWon() {
		return gamesWon;
	}
	
	
	void correctGuess() {
		this.currentScore+=20;
	}

	void wrongGuess() {
		this.currentScore-=10;
		if (this.currentScore < 0) {
			this.currentScore = 0;
		}
	}
	
	void bonus(int lives) {
		this.gamesWon++;
		this.currentScore +=(lives*50);
	}
	

	
	void endingMessage() {
//		System.out.println("-------------------------------------");
		System.out.println("Player : " + name);
		System.out.println("Current Round Score : " + currentScore);
		System.out.println("Games Won : " + gamesWon);
		System.out.println("High Score : " + highScore);
		System.out.println("-------------------------------------");
	}
	
	
	
	
	
	
	
	void resetCurrentScore() {
		this.currentScore =0;
		
	}
	
	void updateHighScore() {
		if (this.currentScore > this.highScore) {
			this.highScore = this.currentScore;
			System.out.println("NEW HIGH SCORE ACHIEVED : " + highScore);
		}
	}
	
	
	
}
