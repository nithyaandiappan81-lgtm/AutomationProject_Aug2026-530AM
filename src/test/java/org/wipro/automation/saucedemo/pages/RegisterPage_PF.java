package org.wipro.automation.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.wipro.automation.saucedemo.utlities.ReadPropertiesFiles;

public class RegisterPage_PF 
{

	WebDriver driver;
	
	public RegisterPage_PF(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}



	@FindBy(id="user-name")
	WebElement username_textbox;
	
	@FindBy(name="password")
	WebElement password_textbox;
	
	@FindBy(css="[type='submit']")
	WebElement login_button;
	
	@FindBy(css="[title='Create new Rediffmail account']")
	WebElement new_id;
	
	@FindBy(css="[placeholder='Enter your full name']")
	WebElement full_name;
	
	@FindBy(css="[placeholder='Enter Rediffmail ID']")
	WebElement mail_id;
	
	@FindBy(css="[value='Check availability']")
	WebElement availability_yes;
	
	@FindBy(css="[placeholder='Enter password']")
	WebElement Password_reg;
	
	@FindBy(css="[placeholder='Retype password']")
	WebElement retype_password;
	
	@FindBy(xpath="//select[contains(@name,'DOB_Day')]")
	WebElement dob_day;
	
	@FindBy(xpath="//select[contains(@name,'DOB_Month')]")
	WebElement dob_month;
	
	@FindBy(xpath="//select[contains(@name,'DOB_Year')]")
	WebElement dob_year;
	
	@FindBy(xpath="//select[contains(@name,'country')]")
	WebElement country;
	
	@FindBy(xpath="//select[contains(@name,'city')]")
	WebElement city;
	
	@FindBy(xpath="//label[text()='Female']")
	WebElement gender;
	
	@FindBy (css="[placeholder='Enter recovery email']")
	WebElement Recovery_email;
	
	@FindBy (id="mobno")
	WebElement mobile_number;
	
	public void enter_username_textbox(String uname) throws Exception
	{
	//	WebElement username_textbox = driver.findElement(By.id(ReadPropertiesFiles.read_element_file("login_username_id")));
		
		username_textbox.sendKeys(uname);
	}
	
	public void enter_password_textbox(String pass) throws Exception
	{
		password_textbox.sendKeys(pass);
	}
	
	public void click_loginbttn_button() throws Exception
	{
		login_button.click();
	}
	public void click_new_Rediffmail_id()
	{
		new_id.click();
	}
	public void Enter_full_name(String name)
	{
		full_name.sendKeys(name);
	}
	public void Enter_rediffmail_id(String mailid)
	{
		mail_id.sendKeys(mailid);
	}
	public void check_availability()
	{
	  availability_yes.click();
	}
	public void Reg_password(String password)
	{
		
	  Password_reg.sendKeys(password);
	}
	public void retype_password(String retypepassword)
	{
		retype_password.sendKeys(retypepassword);
		
	}
	public void date_of_birth()
	{ 
		dob_day.sendKeys("27");
	}
	
	public void date_of_month()
	{
	   dob_month.sendKeys("JUL");
	}
	public void date_of_year()
	{
		dob_year.sendKeys("1982");
	}
	
	public void country_name()
	{
		country.sendKeys("India");
	}
	
	public void city_name()
	{
	   city.sendKeys("Chennai");
	}
	
	public void gender_select()
	{
		gender.click();
	}
	
	public void recovery_email()
	{
		Recovery_email.sendKeys("nithya.andiappan82@gmail.com");
	}
	
	public void mobile_number()
	{
		mobile_number.sendKeys("9952094640");
	}
}


