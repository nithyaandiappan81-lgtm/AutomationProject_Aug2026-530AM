package org.wipro.automation;

public class AICode 
{

	//write a java code which will give me fabonacci series of n numbers
	public static void main(String[] args)
	{
		int n = 10; // number of terms in the Fibonacci series
		int firstTerm = 0, secondTerm = 1;
		
		System.out.println("Fibonacci Series of " + n + " numbers:");
		
		for (int i = 1; i <= n; ++i) 
		{
			System.out.print(firstTerm + " ");
			
			// compute the next term
			int nextTerm = firstTerm + secondTerm;
			firstTerm = secondTerm;
			secondTerm = nextTerm;
		}
	}
	
}
