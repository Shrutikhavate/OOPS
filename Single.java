/*Question:
Create a class Person with attributes name and age.
Create another class Student that inherits from Person and adds rollNo.
Display all details using a method.*/

package Oops;
class Person
{
	protected
	String nm;
	int age;
	Person(String nm,int age)
	{
		this.nm=nm;
		this.age=age;
	}
	public void display1()
	{
		System.out.print("NAME:"+nm+" | "+"AGE:"+age);
	}
}
class Studenttt extends Person
{
	int rno;

	Studenttt(String nm, int age,int rno)
	{
		super(nm,age);
		this.rno=rno;
	}
	public void display2()
	{
		System.out.print(" | "+"ROLL NO:"+rno);
	}
}
public class Single 
{
	public static void main(String[]args)
	{
	
	Studenttt s = new Studenttt("Shruti", 22, 12);
	s.display1();
	s.display2();
	
	}
}
