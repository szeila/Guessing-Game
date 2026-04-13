import java.util.Random;
import java.util.Scanner;
public class GuessingGame {
	public static void main(String [] args){
	Scanner userInput = new Scanner(System.in);
	Random randomNumber = new Random();
	
	System.out.println("Welcome to the Guessing Number Game!");
	
	int guessNumber = randomNumber.nextInt(50)+1;
	System.out.println("Guess the number from 1-50");
	System.out.println();
	
	int attempts = 1;
	int userGuess = 1;
	
	while(true){ // mag l-loop hangga't di na meet yung condition na if conditions
		System.out.print("Enter a number(Attempt # " + attempts + "): ");
		
			if (!userInput.hasNextInt()){ //condition pag hindi integer ang ininput ni user
				System.out.println("Invalid Input. Please enter an Integer! ");
				break;
			} 
			
			userGuess = userInput.nextInt();
			
			
			if (userGuess < 1 || userGuess > 50){ // condition pag more than 50 and less than 1
				System.out.println("Invalid Input. Please enter a number from 1-50 only.");
				break;
			} else if  (userGuess == guessNumber){ // correct answer
				System.out.println("Congratulations, you got it right after " + attempts + " attempts!" );
				break;
			} else if (userGuess > guessNumber){ // pag mas mataas ang userGuess
				System.out.println("The guess number is less than " + userGuess);
			} else {// pag mas mababa ang userGuess
				System.out.println("The guess number is greather than " + userGuess);
			}
		attempts++;
	}
	
	}
}