/*
 * Create a class Car with attributes brand, model, and year.
 *  Create objects for different cars and display their details.
 */
package Oops;
import java.util.*;
class Cars
{
	private
		String brand,model;
		int year;
	Scanner sc=new Scanner(System.in);
	public void getData()
	{
		System.out.print("Enter the Brand:");
		brand=sc.nextLine();
		System.out.print("Enter Model:");
		model=sc.nextLine();
		System.out.print("Enter Year:");
		year=sc.nextInt();
	}
	public void display()
	{
		System.out.println("BRAND:"+brand+" | "+"Model:"+model+" | "+"Year:"+year);
	}
	
}
public class Ques1 
{
	public static void main(String[]args)
	{
		Cars c1=new Cars();
		c1.getData();
		Cars c2=new Cars();
		c2.getData();
		Cars c3=new Cars();
		c3.getData();
		
		System.out.println("~~~~~~~~CAR DETAILS~~~~~~~");
		c1.display();
		c2.display();
		c3.display();
		
	}
}
