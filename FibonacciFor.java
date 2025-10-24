import java.util.*;
class FibonacciFor
 {
    public static void main(String[] args) 
	{
        int n, a = 0, b = 1,c;
        Scanner sc = new Scanner(System.in);
		System.out.println(a);
		System.out.println(b);
        System.out.print("Enter the number of terms: ");
        n = sc.nextInt();
        System.out.println("Fibonacci Series:");
        for (int i = 1; i <= n; i++) {
            c=a+b;
			System.out.println(c);
			a=b;
			b=c;
        }
    }
}
