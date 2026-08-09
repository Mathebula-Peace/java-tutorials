public class Example5
{
	public static void main(String[] args)
	{
		/*
		Java Data Types
		Two group of data types
		- Primitive data type
		- Non-primitive data type
		
		* Primitive Data type
		- it specifies  the type of variable and kind of values it can hold.
		
		8 primitive data types
		* byte - stores wholes numbers from -127 to 127
		* short - stores whole numbers from - thousand to + thousand
		* int - stores whole numbers from - million to + million
		* long - stores whole numbers from -billion to + billion
		* float - stores fraction numbers. Sufficient for storing 
		  6 to 7 decimal digits
		* double - stores fraction  numbers. Sufficient for storing
		  15 to 16 decimal digits
		* boolean - stores true or false values
		* char - stores a single character/letter or ASCII values
	
		*/
		
		int items = 50;
		double costPerItem = 50.99;
		double totalCost = items * costPerItem;
		char currency = '$';
		
		System.out.println("Number of items " + items);
		System.out.println("Cost per item " + currency +costPerItem);
		System.out.println("Total cost " + currency + totalCost);
		
		/*
		Inside main(), complete the following steps:
		Declare an int named studentID and assign it a value
		Declare a double named score and assign it a value (use a decimal)
		Declare a char named grade and assign it a single character (in single quotes)
		Print all three values
		*/
	}
}