package testngdemo;

import org.testng.annotations.Test;

public class TestScenario9 
{

	@Test
	public void first_test() 
	{
		System.out.println("This is the first test case");
	}
	
	@Test(groups="Regression")
	public void second_test() 
	{
		System.out.println("This is the second test case");
	}
	
	@Test
	public void third_test() 
	{
		System.out.println("This is the third test case");
	}
	
	@Test(groups="Regression")
	public void fourth_test() 
	{
		System.out.println("This is the fourth test case");
	}
	
	@Test(groups="Regression")
	public void fifth_test() 
	{
		System.out.println("This is the fifth test case");
	}
	
	@Test
	public void sixth_test() 
	{
		System.out.println("This is the sixth test case");
	}
	
}
