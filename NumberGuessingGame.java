/*1. Store a random integer in a variable.
 *2. create an variable that store input form the user in a variable.
 *3. check if the user input match the random integer in a loop for a number of time.
 */

import java.util.Scanner;
public class NumberGuessingGame {
	public static void main(String[] arg) {
		//Store integers from 0 to 100.
		int number = (int)(Math.random()* 10 + 1);
		//Store integer form user;
		System.out.println("Enter a integer from 0 to 10: ");
		System.out.println("You have 3 trys: ");
		Scanner input = new Scanner(System.in);
		int userGuess = input.nextInt(); 
		int numberOfGuess = 3 - 1;
		
		for (int currentGuess = 2;  currentGuess > 0;  currentGuess--) {
			if(number != userGuess) {
				System.out.println("Incorect");
				System.out.println("You have "+ numberOfGuess + " trys");
				numberOfGuess--;
			}
		
			else {
				System.out.println("Correct!\n You guess the number!");
				break;
			}
			System.out.println("Enter a number: ");
			userGuess = input.nextInt(); 
		}
		if(numberOfGuess == 0) {
		System.out.println("Looks like you ran out of trys");
		System.out.println("The correct number was: "+ number);
		}
		
	}
	

}
