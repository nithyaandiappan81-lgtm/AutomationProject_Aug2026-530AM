package testngdemo;

import org.testng.annotations.Test;

public class TestScenario7 
{

	@Test(groups="Smoke")
	public void first_test() 
	{
		System.out.println("This is the first test case");
	}
	
	@Test
	public void second_test() 
	{
		System.out.println("This is the second test case");
	}
	
	@Test(groups="Smoke")
	public void third_test() 
	{
		System.out.println("This is the third test case");
	}
	
	@Test(groups="Sanity")
	public void fourth_test() 
	{
		System.out.println("This is the fourth test case");
	}
	
	@Test
	public void fifth_test() 
	{
		System.out.println("This is the fifth test case");
	}
	
	@Test(groups={"Smoke", "Sanity"})
	public void sixth_test() 
	{
		System.out.println("This is the sixth test case");
	}
	
}
