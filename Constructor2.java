/*Parameterized Constructor
→ Create a class Employee with name, id, and salary.
Use a parameterized constructor to initialize and a method to display employee details.
package Oops;
class Emp
{
	private
		int id;
		float salary;
		String nm;
	Emp(String nm,int id,float salary)
	{
		this.nm=nm;
		this.id=id;
		this.salary=salary;
	}
	public void display()
	{
		System.out.println("NAME:"+nm+" | "+"ID:"+id+" | "+"SALARY:"+salary);
	}
}
public class Constructor2 
{
	public static void main(String[]args)
	{
	Emp e=new Emp("Shruti",1,1100000);
	e.display();
	
	}
}
COPY CONSTRUCTOR */ 
package Oops;
class Emp
{
	private
	    int id;
		float salary;
		String nm;
	Emp(String nm, int id, float salary)
	{
		 this.nm = nm;
		 this.id = id;
		 this.salary = salary;
	}
	Emp(Emp e2)
	{
		this.nm=(e2.nm);
		this.id=(e2.id);
		this.salary=(e2.salary);
	}
	
	public void display()
	{
		System.out.println("NAME:"+nm+" | "+"ID:"+id+" | "+"SALARY:"+salary);
	}
}
public class Constructor2 
{
	public static void main(String[]args)
	{
	Emp e=new Emp("Shruti",1,110000);
	e.display();
	Emp e3=new Emp(e);
	e3.display();
	
	}
}