import java.util.Scanner;

public class WhileLoop
{
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		
		/*
		Loops
		- Loops can exexute a block of code as long as a specified condition is true
		
		Advantages of loop
		- it saves time
		- reduce errors
		- makes code more readable
		
		While loop
		- while loop repeats a block of code as long as a specified condition is true
		
		Syntax
		while(condition)
		{
			// code block to be exexuted
		}
		
		
		*/
		
		int peace = 0;// 0 + 1 = 1, 2, 3
		
		while(peace < 100)
		{
			System.out.println(peace); //0, 1, 2, 
			peace++;
		}
		
		/*
		- Do not forget to increase the variable used in the condition(i++)
		- otherwise the loop will never end!
		
		
		
		*/
		
		
	}
}