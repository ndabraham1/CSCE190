//Marc-Abraham Ndabian Jr.

import java.util.Scanner;
import java.util.Random;

public class Homework03 {
	public static final int MAXROUNDS = 3;

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);

		Random random = new Random();
		
		boolean playAgain = true;

		//Program Begins

		System.out.println("--- Rock, Paper, Scissors: Best of 3 ---");

		while (playAgain) {
			
		System.out.println("\n--- New Game Started ---");

		int wins = 0, losses = 0, round = 1;

		while (round <= MAXROUNDS) {


			System.out.println("\n-- Round "+round+" --");

			System.out.println("Enter move (rock,paper, scissors): ");

			String userchoice = key.nextLine();


			//Computer random
			int computerchoice = random.nextInt(3); //0 1 2 

			String computer = "";

			switch(computerchoice)
			{
			case 0:
				computer = "rock";
				break;
			case 1:
				computer = "paper";
				break;
			case 2:
				computer = "scissors";
				break;
			}
			
			System.out.println("Computer chose:  "+computer);

			//Win or lose algorithmn
			if (userchoice.equalsIgnoreCase("rock") || userchoice.equalsIgnoreCase("paper")
					||userchoice.equalsIgnoreCase("scissors") ) {
				if (userchoice.equalsIgnoreCase(computer)) {
					System.out.println("It's a tie!");
				} else if (userchoice.equalsIgnoreCase("rock") && computer.equals("scissors") ||
						userchoice.equalsIgnoreCase("paper") && computer.equals("rock") || 
						userchoice.equalsIgnoreCase("scissors") && computer.equals("paper") ) {
				System.out.println("You win this round!");
				wins++;
				} else {
					System.out.println("Computer wins this rounds!");
					losses++;
				}
				
			}
			else {
				System.out.println("Invalid choice! Computer wins this round!");
				losses++;
			}
			round++; //increment round
		}
		
		System.out.println("\n--- Game Over ---");
		if (wins > losses) {
			System.out.println("You are the winner! Final score: "+wins+" to "+losses+" ");
		} else if (losses > wins) {
			System.out.println("Computer is the winner! Final score "+losses+" to "+wins+" ");
		} else {
			System.out.println("It's a tie!");
		}
		
		//Ask the user if they want to play again
		System.out.println("\nDo you want to play again? ");
		
		String answer = key.nextLine();
		if (answer.equalsIgnoreCase("yes")) {
			playAgain = true;
		} else {
			playAgain = false;
			System.exit(0);
		}

	}
	}

}
