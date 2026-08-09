import java.util.Scanner;

public class Strings
{
	public static void main(String[] args)
	{
		Scanner keyboard = new Scanner(System.in);
		
		/*
		*Strings are used for storing text
		*String variable contains a collection of 
		 characters surrounded by double quotes ("")
		* String in Java is actually an object, which means it contains 
		  methods that can be perfom a certain operations on strings.
		  
		  String methods
		  - length()
		  String sGreetings = "Hello, my name is Peace";
		  System.out.println("The length of this string is " + sGreetings.length());
		  
		  - toUpperCase() method convects a string to upper case letters
		  String sGreetings = "Hello, my name is Peace";
		  System.out.println(sGreetings.toUpperCase());
		  
		  - toLowerCase() method convects a string to lower case letters
		  String sGreetings = "Hello, my name is Peace";
		  System.out.println(sGreetings.toLowerCase());
		  
		  - indexOf("")
		  * Used for finding a character in a string
		  * returns the index(the position) of the fist 
		    occurrence of a specicified text in a string including whitespace
			String sGreetings = "Hello, my name is Peace";
		    System.out.println(sGreetings.indexOf('P'));
			
		  - charAt()
		  * this method is used to access the character at a specified/ specific 
		    position in a string
			String sGreetings = "Hello, my name is Peace";
			System.out.println(sGreetings.charAt(0));
			System.out.println(sGreetings.charAt(7));
			System.out.println(sGreetings.charAt(9));
			System.out.println(sGreetings.charAt(15));
			System.out.println(sGreetings.charAt(18));
			
			Comparing strings
			* To compare two strings, you can use the equals() method
			String text1 = "Emma";
			String text2 = "Emma";
			
			String text3 = "Peace";
			String text4 = "Kurhula";
			
			System.out.println(text1.equals(text2)); // true
			System.out.println(text3.equals(text4)); // false
			
			
			Removing WhiteSpaces
			* The trim() method removes whitespace from the beggining 
			  and the end of a string
			  String text1 = "      Emma     ";
			  System.out.println("Before: [" + text1 + "]");
			  System.out.println("After: [" + text1.trim() + "]");
			  
		    concat() method
			* this is used to concatenate strings
			  String text1 = "Emma";
			  String text2 = "Agadagba";
			  System.out.println(text1.concat(text2));
			  System.out.println(text1 + text2);
		*/
		String text1 = "Emma";
		String text2 = "Agadagba";
		System.out.println(text1.concat(text2));
		System.out.println(text1 + text2);
	}
}