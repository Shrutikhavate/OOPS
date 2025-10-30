/*
 * Write a program to create a class Student that initializes
 *  name, roll number, and marks using a constructor and displays them.
 */

package Oops;
import java.util.*;
class Stud
{
	private
		String nm;
		int rno;
		int[]mrk=new int[3];
	Stud(String nm,int rno,int[]mrk)
	{
		this.nm=nm;
		this.rno=rno;
		this.mrk=mrk;
	}
	public void display()
	{
		System.out.println("~~~~~~STUDENT DETAILS~~~~~");
		System.out.print("NAME:"+nm+" | "+"ROLL NO:"+rno+" | ");
		System.out.print("MARKS OF 3 SUBJECTS:");
		for(int i=0;i<3;i++)
		{
			System.out.print(mrk[i]+" ");
		}
			
	}
}
public class Ques2 
{
	public static void main(String[]args)
	{
		int arr[]= {20,20,20};
		Stud s=new Stud("Shruti",1,arr);
		s.display();
		
		
	}

}
