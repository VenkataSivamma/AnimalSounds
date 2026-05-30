package One;
import java.util.*;
public class Calculator 
{
	public void add(int a,int b)
	{
		int sum=a+b;
		System.out.println("sum"+sum);
	}
	public void add(double a,double b)
	{
		double sum=a+b;
		System.out.println("sum"+sum);
	}
	public void add(int a,int b,int c)
	{
		int sum=a+b+c;
		System.out.println("sum"+sum);
	}
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=s.nextInt();
		int c=s.nextInt();
		double a1=s.nextDouble();
		double b1=s.nextDouble();
		Calculator c1=new Calculator();
		c1.add(a, b);
		c1.add(a1, b1);
		c1.add(a,b,c);
	}
}