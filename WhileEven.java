import java.util.*;
class WhileEven
{
	public static void main(String [] args)
	{
		int i,n;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		n = sc.nextInt();
		i=2;
		while(i<=n)
		{
			System.out.println(i);
			i+=2;
		}
	}
}