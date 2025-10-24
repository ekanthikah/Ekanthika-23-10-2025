import java.util.Scanner;
class Switch
{
	public static void main(String [] args)
	{
		int a,b;
		char op;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter value for a:");
		a=sc.nextInt();
		System.out.println("enter value for b:");
		b=  sc.nextInt();
		System.out.println("Enter the operation to be performed (+, -, *):");
        op = sc.next().charAt(0); 
		switch (op)
		{
			case '+':
			 System.out.println("Addition opertion:"+(a+b));
			 break;
			case '-':
			 System.out.println("Subtraction operation:"+(a-b));
			 break;
			case '*':
			System.out.println("Multiplication operation:"+(a*b));
			 break;
			default:
			 System.out.println("Invalid input.");
		}
	}
}
		
