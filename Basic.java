package Oops;
import java.util.*;

class Student
{
	private
		int rno;
		String nm;
	Scanner sc=new Scanner(System.in);
	public void getData()
	{
		System.out.print("Enter Roll no.:");
		rno=sc.nextInt();
		sc.nextLine(); // consume leftover newline
		System.out.println("Enter Name:");
		nm=sc.nextLine();
		
	}
	public void display()
	{
		System.out.println("Name:"+nm+"  "+"Roll no:"+rno);
	}
	
}
public class Basic 
{
	public static void main(String[]args)
	{
		Student s=new Student();
		s.getData();
		s.display();
	}

}
