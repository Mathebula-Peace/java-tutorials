import java.util.Scanner;

public class NestedStatement
{
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		/*
		Nested if statement
		- A nested if statement lets you check for a condition only if 
		  condition is already true
		
		Syntax
		if(condition1){
			code to run if condition1 is true
			if(condition2){
				code to run if condition2 is true
			}
		}
		*/
		
		/*int x = 15;
		int y = 25;
		
		if(x > 10) // true
		{
			System.out.println("x is greater than 10");
			if(y > 20)// true
			{
				System.out.println("y is greater than 20");
			}
		}*/
		
		// declaring
		int iAge;
		String sIsCitizen;
		
		// prompting
		System.out.println("How old are you?: ");
		iAge = kb.nextInt();
		System.out.println("Are you a citizen?: ");
		sIsCitizen = kb.next();
		
		// checking the condition
		if(iAge >= 18)
		{
			System.out.println("You are old enough to vote.");
			
			// nested if
			if(sIsCitizen.equals("Yes"))
			{
				System.out.println("And you are a citizen, so you can vote");
			}else
			{
				System.out.println("But you are not a citizen");
			}
		}else{
			System.out.println("You are noy old enough to vote");
		}
		
		
	}
}