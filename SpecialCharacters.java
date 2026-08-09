import java.util.Scanner;

public class SpecialCharacters
{
	public static void main(String[] args)
	{
		Scanner keyboard = new Scanner(System.in);
		/*
		backslash escape character\n
		- The backslash(\) escape character turn special characters into string characters\n\n
		
		Escape character		Results		Description
		\'						'			Single quote
		\"						"			Double quote
		\\						\			Backslash
		\n									New Line
		\t									Tab
		
		*/
		
		String text = "\n\tWe are the so-called \"Vikings\" from the north.\n\n\t It\'s alright.";// double quote
		//String txt = "It\'s alright"; // single quote
		
		System.out.println(text);
		//System.out.println(txt);
	}
}