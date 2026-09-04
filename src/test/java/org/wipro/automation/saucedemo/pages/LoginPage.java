package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.wipro.automation.saucedemo.utlities.ReadPropertiesFiles;

public class LoginPage 
{

	WebDriver driver;
	
	

	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}

	public void enter_username_textbox(String uname) throws Exception
	{
		driver.findElement(By.id(ReadPropertiesFiles.read_element_file("login_username_id"))).sendKeys(uname);
	}
	
	public void enter_password_textbox(String pass) throws Exception
	{
		driver.findElement(By.name(ReadPropertiesFiles.read_element_file("login_password_name"))).sendKeys(pass);
	}
	
	public void click_loginbttn_button() throws Exception
	{
		driver.findElement(By.cssSelector(ReadPropertiesFiles.read_element_file("login_loginbttn_css"))).click();
	}
	
}
