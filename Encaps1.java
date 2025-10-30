/*
 Create a class Account with private data members accountNumber, balance.
	Write methods setAccountDetails() and displayAccountDetails().
	Add a deposit() and withdraw() method that update balance safely
 */
package Oops;
import java.util.*;
class Account
{
	private
	long accountNumber;
	double balance;
	Scanner sc=new Scanner(System.in);
	public void setAccountDetails()
	{
		System.out.print("Enter Account Number:");
		accountNumber=sc.nextLong();
		System.out.print("Enter Balance:");
		balance=sc.nextDouble();
	}
	public void displayAccountDetails()
	{
		System.out.println("\nACCOUNT DETAILS");
		System.out.println("Account Number:"+accountNumber);
		System.out.println("Balance:"+balance);
	}
	public void deposit()
	{
		System.out.print("Enter amount you want to deposit:");
		int deposit=sc.nextInt();
		balance=balance+deposit;
		
	}
	public void withdraw()
	{
		System.out.println("Enter amount you want to withdraw:");
		int withdraw=sc.nextInt();
		balance=balance-withdraw;
	}
}
public class Encaps1 
{
	public static void main(String[]args)
	{
		Account a=new Account();
		a.setAccountDetails();
		a.displayAccountDetails();
		a.deposit();
		a.displayAccountDetails();
		a.withdraw();
		a.displayAccountDetails();
	}

}
