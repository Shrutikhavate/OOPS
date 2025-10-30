//parameterized
package Oops;

class Stuudent
{
	private
	int rno;
	String nm;
	Stuudent(String nm,int rno)
	{
		this.nm=nm;
		this.rno=rno;
	}
	public void display()
	{
		System.out.println("Name:"+nm+" | "+"Roll no:"+rno);
	}
}
public class Constructor 
{
	public static void main(String[]args)
	{
	Stuudent s1=new Stuudent("Shruti",1);
	s1.display();
	Stuudent s2=new Stuudent("Priyanka",2);
	s2.display();
	Stuudent s3=new Stuudent("Pooja",3);
	s3.display();
	}	
}
