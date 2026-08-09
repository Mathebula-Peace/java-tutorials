import java.util.Scanner;

public class SwitchStatement
{
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		
		/*
		Switch statement
		- The switch statement selects one of the many code blocks to be executed
		- The switch expression is evaluated once
		- The results is compared with each case value
		- If there is a match, the maching block of code runs
		- The break statement stops the switch after the matching case has run
		- The dafault statement runs if there is no match
		
		
		Syntax
		switch(expression){
			case x:
			// code block
			break;
			case y:
			// code block
			break;
			default:
			// code block
		}
		*/
		
		/*int day = 5;
		switch(day){
			case 1: 
			System.out.println("Monday");
			break;
			case 2: 
			System.out.println("Tuesday");
			break;
			case 3: 
			System.out.println("Wedneday");
			break;
			case 4: 
			System.out.println("Thursday");
			break;
			case 5: 
			System.out.println("Friday");
			break;
			case 6: 
			System.out.println("Saturday");
			break;
			case 7: 
			System.out.println("Sunday");
			break;
			default:
			System.out.println("The day does not exisist");
			
			/*
			Break Keyword
			- When java reaches a break keyword, it breaks out the switch block
			- This will stop the execution of more code and case testing inside the block
			- When match is found and the job is done, then it's time fore break. 
			  There is no need for testing.
			- A break can save a lot of execution time because it ignores the execution of all
			  the rest of the code in the switch block
			  
			  Default Keyword
			  - specifies some code to run if there is no match
			  - it is used as the last statement in the switch block, it does not need the break.
			
		}*/
		
		/*int iDay;
		
		System.out.print("Enter the day: ");
		iDay = kb.nextInt();
		
		switch(iDay)
		{
			case 1: 
			System.out.println("Monday");
			break;
			case 2: 
			System.out.println("Tuesday");
			break;
			case 3: 
			System.out.println("Wedneday");
			break;
			case 4: 
			System.out.println("Thursday");
			break;
			case 5: 
			System.out.println("Friday");
			break;
			case 6: 
			System.out.println("Saturday");
			break;
			case 7: 
			System.out.println("Sunday");
			break;
			default:
			System.out.println("The day does not exisist");
		}*/
		
		String sName;
		System.out.print("Enter your name: ");
		sName = kb.next();
		
		switch(sName)
		{
			case "Peace":
			System.out.println("Hello Peace");
			break;
			case "Joy":
			System.out.println("Hello Joy");
			break;
			case "Emma":
			System.out.println("Hello Emma");
			break;
			default:
			System.out.println("Name does not exist");
		}
	}
}