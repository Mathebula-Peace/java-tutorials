import java.util.Scanner;

public class CountDown
{
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		
		//Count Down
		int iCountDown;
		
		System.out.print("Enter your number: ");
		iCountDown = kb.nextInt(); // 10, 9, 8, 7
		
		while(iCountDown > 0) //
		{
			System.out.println(iCountDown); //10, 9, 8
			iCountDown--;
		}
		
		System.out.println("Happy New Year!!!!!!!!!!");
	}
}