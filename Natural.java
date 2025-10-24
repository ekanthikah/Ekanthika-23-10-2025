import java.util.*;
class Natural
{
	public static void main(String []args)
	{
		int total,n,i;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number:");
		n = sc.nextInt();
		total=0;
		for(i=1;i<=n;i++)
		{
			total+=i;
			System.out.println("Sum of numbers from 1 to " + N + " is " + total);
		}
	}
}
