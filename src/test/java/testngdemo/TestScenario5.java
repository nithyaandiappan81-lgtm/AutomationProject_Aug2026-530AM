package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario5 
{

	@Test
	public void first_test() 
	{
		System.out.println("This is the first test case");
	}
	
	@Test(enabled=true)
	public void second_test() 
	{
		System.out.println("This is the second test case");
	}
	
	@Test
	public void third_test() 
	{
		System.out.println("This is the third test case");
		
		Assert.assertEquals("Test", "Test1");
	}
	
	@Test(dependsOnMethods = {"third_test"})
	public void fourth_test() 
	{
		System.out.println("This is the fourth test case");
	}
	
	@Test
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
