package org.wipro.automation.saucedemo.data;

import org.testng.annotations.DataProvider;

public class TestDataDriven 
{

	
	@DataProvider(name="login")
	public Object[][] login_data()
	{
		//String data1 = "standard_user";
		//Object[] data2 = {"standard_user","secret_sauce"};  //1-Dimensional array
		Object[][] data3 = {{"standard_user","secret_sauce"},{"standard_user","gjbuvu"},{"bujvbujvh","vujvujv"}};  //2-D
		return data3;
	}
	
}
