import java.util.*;
class SumOfN
{
	public static void main(String [] args)
	{
		int i,n,sum;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value for n:");
		n = sc.nextInt();
		sum = 0;
		i=1;
		while(i<=n)
		{
			sum+=i;
			i++;
		}
		System.out.println("Sum of first " + n + " natural numbers is: " + sum);
	}
}
		
