public class Example6
{
	public static void main(String[] args)
	{
		/*
		Java Type Casting
		Type casting means converting one data type into another.
		
		E.g 
		- Turning an int into a double
		
		Two types of casting
		* Widening Casting
		- converting a smaller type to larger type size
		= byte -> short -> char -> int -> long -> float -> double
		
		* Narrowing Casting
		- converting a larger type to a smaller type size
		- Must be done manually by placing te type in parentheses()
		  infront of the value
		= double -> float -> long -> int -> char -> short -> byte
		*/
		
		// Widening Casting
		int myInt = 5;
		double myDouble1 = 5;
		double myDouble = myInt; // Automatic casting: int to double
		
		System.out.println(myInt);
		System.out.println(myDouble);
		System.out.println(myDouble1);
		
		//Narrowing Casting
		double myDouble2 = 9.85;
		int myInt1 = (int) myDouble2;// Manual casting: double to int
		
		System.out.println(myDouble2);
		System.out.println(myInt1);
	}
}