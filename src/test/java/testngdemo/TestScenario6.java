package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario6 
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
	}
	
	@Test
	public void third_test() 
	{
		System.out.println("This is the third test case - step1");
		
		SoftAssert sa = new SoftAssert();
		
		sa.assertEquals("Hello", "Hello","message - this is not matching");
		
System.out.println("This is the third test case - step2");
		
		sa.assertEquals("Hello", "Hello TestNG","message - this is not matching");  //fail
		
System.out.println("This is the third test case - step3");
		
		sa.assertEquals("Hello", "Hello","message - this is not matching");
		
System.out.println("This is the third test case - step4");
		
		sa.assertEquals("Hello", "Hello TestNG","message - this is not matching");  //fail
		
		sa.assertAll();
	}
	
	@Test
	public void fourth_test() 
	{
		System.out.println("This is the fourth test case");
	}
	
	@Test
	public void fifth_test() 
	{
		System.out.println("This is the fifth test case");
		
		Assert.assertEquals("Hello", "Hello");
	}
	
	@Test
	public void sixth_test() 
	{
		System.out.println("This is the sixth test case");
	}
	
}
