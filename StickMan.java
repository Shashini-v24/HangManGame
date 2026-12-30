package hangman;

public class StickMan {
	public static void stickMan(int lives) {
		switch (lives) {
		
		case 6: 
			System.out.println("\n  +----+");
			System.out.println("  |    |");
			System.out.println("       |");
			System.out.println("       |");
			System.out.println("       |");
			System.out.println("       |");
			System.out.println("========");
			break;
		
		case 5:
			System.out.println("\n  +----+");
			System.out.println("  |    |");
			System.out.println("  O    |");
			System.out.println("       |");
			System.out.println("       |");
			System.out.println("       |");
			System.out.println("========");
			break;
			
		case 4:
			System.out.println("\n  +----+");
			System.out.println("  |    |");
			System.out.println("  O    |");
			System.out.println("  |    |");
			System.out.println("       |");
			System.out.println("       |");
			System.out.println("========");
			break;
			
		case 3:
			System.out.println("\n  +----+");
			System.out.println("  |    |");
			System.out.println("  O    |");
			System.out.println(" /|    |");
			System.out.println("       |");
			System.out.println("       |");
			System.out.println("========");
			break;
			
		case 2:
			System.out.println("\n  +----+");
			System.out.println("  |    |");
			System.out.println("  O    |");
			System.out.println(" /|"+"\\" +"   |");
			System.out.println("       |");
			System.out.println("       |");
			System.out.println("========");
			break;
			
		case 1:
			System.out.println("\n  +----+");
			System.out.println("  |    |");
			System.out.println("  O    |");
			System.out.println(" /|"+"\\" +"   |");
			System.out.println(" /     |");
			System.out.println("       |");
			System.out.println("========");
			break;
			
		case 0:
			System.out.println("\n  +----+");
			System.out.println("  |    |");
			System.out.println("  O    |");
			System.out.println(" /|"+"\\" +"   |");
			System.out.println(" / "+"\\" +"   |");
			System.out.println("       |");
			System.out.println("========");
			break;
			
		}
	}
}
