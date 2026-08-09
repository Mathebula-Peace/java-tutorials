import java.util.Scanner;

public class JavaConditions
{
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		
		/*
		Java Conditions and if statements
		- Conditions and if statements let you control the flow of your program
		  or decide which code runs and which code skips
		- Every if statement needs a condition that results in true or false
		- This means that if statements work hand-in-hand with the boolean values
		
		* Use if to specify a block of code to be executed, if a specified condition is true
		* Use else to specify a block of code to be executed, if the same condition is false
		* Use else if to specify a new condition to test, if the first condition is false
		* Use switch to specify many alternative blocks of code to be executed
		
		Syntax
		if(condition){
			block of code to be executed if the condition is true
		}
		
		The else Statement
		- The else statement lets you run a block of code whe the condition in the if statement is false
		
		Syntax
		if(condition){
			block of code to be executed if the condition is true
		}else{
			block of code to be executed if the condition is false
		}
		
		
		int iNum1 = 2;
		int iNum2 = 4;
		
		if(iNum1 == iNum2){// false
			System.out.println("Equal");
		}else{
			System.out.println("Not Equal");
		}
		
		0 - 49 failed
		50 - 79 passed
		80 - 100 passed with distinction
		
		*/
		
		String sFullName;
		int iMarks;
		
		// prompting the user for inputs
		System.out.println("Enter your full name: ");
		sFullName = kb.nextLine();
		System.out.println("Enter your Mathematics marks: ");
		iMarks = kb.nextInt();
		
		// check if the user passed mathematics or failed
		if(iMarks >= 0 && iMarks < 50){
			System.out.println("You Failed the exam");
		}else if(iMarks >= 50 && iMarks < 80){
			System.out.println("You Passed the exam");
		}
		else if(iMarks >= 80 && iMarks <= 100){
			System.out.println("You Passed the exam with distinction");
		}
		else{
			System.out.println("Marks does not exist");
		}
	}
}