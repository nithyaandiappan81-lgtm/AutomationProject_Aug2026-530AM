package org.wipro.automation.saucedemo.testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitialiseDriver;
import org.wipro.automation.saucedemo.data.TestDataDriven;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.pages.LoginPage_PF;

public class LoginScenario_DDF extends InitialiseDriver
{
	

	@Test(dataProvider="login", dataProviderClass=TestDataDriven.class)
	public void tc01_validate_login_functionality_with_valid_data(String username, String password) throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username_textbox(username);
		login.enter_password_textbox(password);
		login.click_loginbttn_button();
		
	}

	
}
