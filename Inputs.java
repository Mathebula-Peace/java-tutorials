import java.util.Scanner;

public class Inputs
{
	public static void main(String[] args)
	{
		Scanner keyboard = new Scanner(System.in);
		/*
		Scanner
		* This is a scanner class
		* The name/type of the class that the object should be based on
		
		keyboard
		* The name of the object
		- The name you want to use in your program to refer to the keyboard/to get the 
		 inputs from the user.
		- The name must always start with a lower-case
		- You can use any name you want, e.g kb or input.
		
		new
		* Java keyboard
		
		Scanner
		*This is a scanner method
		* A call to the Scanner method in the Scanner class
		* This method constructs(creates) the object called keyboard
		* This method is called a constructor method.
		
		Inputs methods
		* Reads real values
		- nextDouble()
		E.g 
		double rAmount;
		rAmount = keyboard.nextDouble();
		
		* Reads integers
		- nextInt()
		E.g 
		int iAge;
		iAge = keyboard.nextInt();
		
		* Reads String
		- nextLine()
		E.g 
		String sName;
		sName = keyboard.nextLine();
		
		* Reads single word
		- next()
		E.g 
		String sName;
		sName = keyboard.next();
		*/
		
		/*
		Ask a user for a name
		ask for age
		output "Hello username, you are age years old"
		*/
		
		// Declaring variables
		String sName;
		int iAge;
		
		//Input
		System.out.print("What is your name? ");
		sName = keyboard.nextLine(); // receives the inputs from the user and assign it to the variable name
		System.out.print("How old are you? ");
		iAge = keyboard.nextInt(); // receives the inputs from the user and assign it to the age
		
		//Output
		System.out.println("Hello " + sName + " , you are " + iAge + " years old.");
	}
}