import java.util.*;
class  ForOddeve
{
	public static void main(String [] args)
	{
		int n,i;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		n = sc.nextInt();
		for (i=1;i<=n;i++)
		{
			if (i%2==0)
			{
				System.out.println(i+"is Even");
				break;
			}
			else
			{
				System.out.println(i+"is Odd");
				break;
			}
		}
	}
}