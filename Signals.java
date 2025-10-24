import java.util.*;
class Signals
{
	public static void main(String [] args)
	{
		String sig;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the signal color(RED,GREEN,ORANGE)");
		sig = sc.nextLine();
		switch (sig)
		{
			case "RED":
				System.out.println("STOP!");
				break;
			case "GREEN":
				System.out.println("GO!");
				break;
			case "ORANGE":
				System.out.println("SLOW DOWN!");
				break;
			default:
				System.out.println("Enter a valid input.");
		}
	}
}