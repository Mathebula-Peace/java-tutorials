import java.util.Scanner;

public class DoWhile
{
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		/*
		Do/While
		- This loop will execute the code block once, before checking if the condition is true.
		- Then it will repeat the loop as long as the condition is true
		
		Syntax 
		do{
			code block to be executed
		}while(condition)
		*/
	
		int code = 5;
		
		do{
			System.out.println(code);
			code++;
		}while(code < 10);
	}
}