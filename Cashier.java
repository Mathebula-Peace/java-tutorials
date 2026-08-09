import java.util.Scanner;

public class Cashier
{
	public static void main(String[] args)
	{
		Scanner keyboard = new Scanner(System.in);
		
		// Declare the variables
		double totalBill, cashGiven, change;
		
		// Prompt a user for inputs
		System.out.print("Enter total bill amount R");
		totalBill = keyboard.nextDouble();
		System.out.print("Enter cash given by the customer R");
		cashGiven = keyboard.nextDouble();
		
		// Calculate the change
		change = cashGiven - totalBill;
		
		// Display the change to the cashier
		System.out.println("Given change of R" + change);
	}
}