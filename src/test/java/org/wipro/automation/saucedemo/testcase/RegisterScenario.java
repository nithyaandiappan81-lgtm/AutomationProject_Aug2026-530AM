package org.wipro.automation.saucedemo.testcase;

import org.testng.annotations.Test;
import org.wipro.automation.saucedemo.base.InitialiseDriver;
import org.wipro.automation.saucedemo.pages.RegisterPage_PF;

public class RegisterScenario extends InitialiseDriver
{
	

	@Test
	public void tc02_validate_register_functionality_with_valid_data() throws Exception
	{
		RegisterPage_PF reg = new RegisterPage_PF(driver);
		reg.click_new_Rediffmail_id();
		Thread.sleep(300);
		reg.Enter_full_name("Nithya");
		Thread.sleep(300);
		reg.Enter_rediffmail_id("Nithya.andiappan81");
		Thread.sleep(300);
		reg.check_availability();
		Thread.sleep(300);
		reg.Reg_password("Nithya@2026");
		Thread.sleep(300);
		reg.retype_password("Nithya@2026");
		Thread.sleep(300);
		reg.date_of_birth();
		Thread.sleep(300);
		reg.date_of_month();
		Thread.sleep(300);
		reg.date_of_year();
		Thread.sleep(300);
		reg.country_name();
        Thread.sleep(300);
        reg.city_name();
		Thread.sleep(300);
		reg.gender_select();
		Thread.sleep(300);
		reg.recovery_email();
		Thread.sleep(300);
		reg.mobile_number();
		Thread.sleep(300);
		
		
	}
	
	
	
	
}
