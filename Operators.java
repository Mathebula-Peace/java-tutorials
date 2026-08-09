import java.util.Scanner;

public class Operators
{
	public static void main(String[] args)
	{
		Scanner keyboard = new Scanner(System.in);
		
		/*
		Operators
		* are used to perform operations on variables and values
		Eg
		int x = 100 + 50; (150)
		
		Arithmetic Operators
		+, -, *, /, %, ++, --
		
		= 		x = 5				x = 5
		+= 		x += 3				x = x + 3 
		-=		x -= 3				x = x - 4
		*/
		
		int x = 10;
		int y = 3;
		
		System.out.println(x + y); // 13
		System.out.println(x - y); // 7
		System.out.println(x * y); // 30
		System.out.println(x / y); // 3
		System.out.println(x % y); // 1
		
		// Incremet
		int z = 5;
		z = z + 1; // 6
		z++; // 7 
		System.out.println(z);
		
		int a = 7;
		a++; // 7 + 1
		++a; // 1 + 7
		
		int b = 2;
		b--; // 2 - 1
		--b; // 1 - 2
		
		int savings = 100;
		savings += 50; // savings = 100 + 50
		System.out.println(savings);
		
		/*
		Comparison Operators
		==			Equal to					x == y
		!=			Not equal					x != y
		>			Greater than				x > y
		<			Less than					x < y
		>=			Greater than or equal to	X >= Y
		>=			Less than or equal to		X <= Y
		*/
		
		int c = 4;
		int d = 8;
		System.out.println(c == d);
		System.out.println(c != d);
		System.out.println(c > d);
		System.out.println(c < d);
		System.out.println(c >= d);
		System.out.println(c <= d);
		
		/*
		Logical Operators
		&&	Logical and		Return true if both staatemets are true			x < 5 && x < 10
		||	Logical or		Return true if one of the staatemets is true	x < 5 || x < 4
		!	Logical not		Reverse the results, returns false if the results is true	!(x < 5 && x < 10)
		*/
		
		int e = 4;
		System.out.println(e < 5 && e < 10); // true
		System.out.println(e < 5 || e > 10); // true
		System.out.println(!(e < 5 && e < 10)); // !true = false
	}
}