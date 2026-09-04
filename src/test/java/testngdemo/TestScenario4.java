package testngdemo;

import org.testng.annotations.Test;

public class TestScenario4 
{

	@Test(priority=1)
	public void first_test() 
	{
		System.out.println("This is the first test case");
	}
	
	@Test(priority=2)
	public void second_test() 
	{
		System.out.println("This is the second test case");
	}
	
	@Test
	public void third_test() 
	{
		System.out.println("This is the third test case");
	}
	
	@Test(priority=0)
	public void fourth_test() 
	{
		System.out.println("This is the fourth test case");
	}
	
	@Test(priority=-2)
	public void fifth_test() 
	{
		System.out.println("This is the fifth test case");
	}
	
	@Test(priority=-1)
	public void sixth_test() 
	{
		System.out.println("This is the sixth test case");
	}
	
}
