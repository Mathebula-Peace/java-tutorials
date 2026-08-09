import java.util.Scanner;

public class Maths
{
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		
		/*
		Java Math
		- it has many methods that allows you to perform 
		  mathematical task on numbers
		  
		  Math.max(x,y)
		  - can be used to find the highest value of x and y
		  Math.max(5,10)
		  
		  Math.abs(x)
		  - this method returns the absolute(positive) value of x
		  Math.abs(-5.8)
		  
		  Math.pow(x,y)
		  - this method returns the value of x raised to the power of y
		  Math.pow(2,8)
		  
		  Rounding Methods
		  * Math.round(x)
		  - rounds to the nearest integer
		  * Math.ceil(x)
		  - rounds up(returns the smallest integer greater than or equals to x)
		  * Math.floor(x)
		  - rounds down(returns the largest integer  less than or equals to x)
		  
		  
		  Random Numbers
		  Math.random()
		  - returns a random numbers between 0.0(inclusive) and 1.0(exclusive)
		*/
		
		System.out.println(Math.max(5,10));
		System.out.println(Math.abs(-5.8));
		System.out.println(Math.pow(2,8));  
		
		System.out.println(Math.round(5.5)); // 6 
		System.out.println(Math.ceil(5.1));  // 6.0
		System.out.println(Math.floor(5.9)); //  5.0
		
		System.out.println("Random " + Math.random()); 
		System.out.println(Math.random() * 101);  // randomise from 0 to 100		
	}
}