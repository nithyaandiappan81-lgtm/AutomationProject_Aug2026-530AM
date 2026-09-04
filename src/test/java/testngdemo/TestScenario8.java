package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario8 
{

	@Test
	public void first_test() 
	{
		System.out.println("This is the first test case");
	}
	
	@Test
	public void second_test() 
	{
		System.out.println("This is the second test case");
		
		Assert.assertEquals("Hello", "Hello TestNG");
	}
	
	@Test(groups="Smoke")
	public void third_test() 
	{
		System.out.println("This is the third test case");
	}
	
	@Test
	public void fourth_test() 
	{
		System.out.println("This is the fourth test case");
		
		Assert.assertEquals("Hello", "Hello TestNG");
	}
	
	@Test(groups="Smoke")
	public void fifth_test() 
	{
		System.out.println("This is the fifth test case");
	}
	
	@Test(groups={"Regression", "Sanity"})
	public void sixth_test() 
	{
		System.out.println("This is the sixth test case");
	}
	
}
