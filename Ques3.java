/*
 * Create a class Calculator with multiple add() methods:
add(int, int)
add(double, double)
add(int, int, int)
 */
package Oops;
class Calculator
{
	private
		int sum;
	public void add(int a,int b)
	{
		sum=a+b;
		System.out.println("TOTAL:"+sum);
	}
	public void add(double a,double b)
	{
		double sum=0.0;
		sum=a+b;
		System.out.println("TOTAL:"+sum);
	}
	public void add(int a,int b,int c)
	{
		sum=a+b+c;
		System.out.println("TOTAL:"+sum);
	}
	
	
}
public class Ques3 
{
	public static void main(String[]args)
	{
		Calculator c=new Calculator();
		c.add(10,10);
		c.add(1.2,2.1);
		c.add(20,20,10);
		
	}
	

}
