/*
 Create a class StudentMarks
 Private: name, rollNo, marks[].
 Add methods setMarks(), calculateAverage(), displayResult().
 Ensure marks are between 0 and 100 using encapsulation.
*/
package Oops;
import java.util.*;
class StudentMarks
{
	private
		String nm;
		int i;
		int rno;
		int[]mrk=new int[5];
		int avg;
	Scanner sc=new Scanner(System.in);
	public void getData()
	{
		System.out.print("Enter Name:");
		nm=sc.nextLine();
		System.out.print("Enter Rno:");
		rno=sc.nextInt();
		sc.nextLine();
	}
	public void setMarks() {
	    System.out.println("Enter Marks for 5 subjects (0–100):");
	    for (int i = 0; i < 5; i++) {
	        while (true) {
	            System.out.print("Subject " + (i + 1) + ": ");
	            int mark = sc.nextInt();
	            if (mark >= 0 && mark <= 100) {
	                mrk[i] = mark;
	                break;
	            } else {
	                System.out.println("❌ Invalid! Please enter marks between 0 and 100.");
	            }
	        }
	    }
	}

	public void calculateAverage()
	{
		int sum=0;
		for(i=0;i<5;i++)
		{
			sum=sum+mrk[i];
		}
		 avg = sum / 5;
	}
	public void displayResult()
	{
		System.out.println("~~~STUDENT DATA~~~");
		System.out.println("Name:"+nm+"\n"+"Roll no:"+rno+" ");
		System.out.println("Marks:");
		for(i=0;i<5;i++)
		{
			System.out.print(mrk[i]+" ");
		}
		System.out.println("Average:"+avg);
	}
	
}
public class Encaps2 
{
	public static void main(String[]args)
	{
		StudentMarks s1=new StudentMarks();
		s1.getData();
		s1.setMarks();
		s1.calculateAverage();
		s1.displayResult();
		
		
	}
}
