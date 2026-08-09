import java.util.Scanner;

public class calcPercentage
{
	public static void main(String[] args)
	{
		// Creating an object called keyboard, based on the Scanner class, to read data from keyboad
		Scanner keyboard = new Scanner(System.in);
		
		// Declare variables
		int iTestTotal;
		double rScore, rPercentage;
		
		//Prompt the user to enter the score obtained in the test
		System.out.print("Test score: ");
		rScore = keyboard.nextDouble();
		System.out.print("Test total: ");
		iTestTotal = keyboard.nextInt();
		
		//Calculate the percentage
		rPercentage = rScore / iTestTotal * 100;
		
		// Display the percentage on the screen
		System.out.println("The percentage is " + rPercentage + "%");
	}
}