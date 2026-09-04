package org.wipro.automation.saucedemo.testcase;

import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitialiseDriver;
import org.wipro.automation.saucedemo.pages.LoginPage;
import org.wipro.automation.saucedemo.pages.LoginPage_PF;

public class LoginScenario extends InitialiseDriver
{
	

	@Test
	public void tc01_validate_login_functionality_with_valid_data() throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username_textbox("standard_user");
		login.enter_password_textbox("secret_sauce");
		login.click_loginbttn_button();
		
		//because "this.driver" is null
		
	}
	
	@Test
	public void tc02_validate_login_functionality_with_invalid_password() throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username_textbox("standard_user");
		login.enter_password_textbox("jvbjhv");
		login.click_loginbttn_button();
		
		//because "this.driver" is null
		
	}
	
	@Test
	public void tc03_validate_login_functionality_with_invalid_username() throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username_textbox("vbjsbvs");
		login.enter_password_textbox("jvbjhv");
		login.click_loginbttn_button();
		
		//because "this.driver" is null
		
	}
	
	
	
}
