package org.wipro.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstAutomation {

	WebDriver driver;

	@BeforeMethod
	public void launchBrowser() {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("incognito");

		driver = new ChromeDriver(opt); // launch the browser

		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
        
      //  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		System.out.println(driver.getTitle());
		
		Assert.assertEquals(driver.getTitle(), "Rediffmail - Free Email for Login with Secure Access");
		//we are in the login page

		driver.manage().window().maximize();
		
		
		
		
	}

	@AfterMethod
	public void closeBrowser() {

		// driver.close();  //close the current window
		//driver.quit();   //close all the window
	}

	@Test(enabled=true)
	public void validate_register_functionality() throws Exception {

		driver.findElement(By.cssSelector("[title='Create new Rediffmail account']")).click();
		
		driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).sendKeys("John Doe");
		
		//driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).clear();
		
		WebElement dob_month = driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
		
		Select month = new Select(dob_month);
		month.selectByIndex(5);
		month.selectByValue("07");
		month.selectByVisibleText("AUG");
		month.selectByContainsVisibleText("NO");
		
		//month.deselectAll();
		//month.deselectByVisibleText("NOV");
		
		
		driver.findElement(By.xpath("//label[text()='Female']")).click();
		
		Select country = new Select(driver.findElement(By.id("country")));
		country.selectByVisibleText("United States");
		
		Thread.sleep(Duration.ofSeconds(5));
		
		country.selectByVisibleText("India");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		WebElement city_dropdown = driver.findElement(By.xpath("//select[contains(@name,'city')]"));
		
		wait.until(ExpectedConditions.textToBePresentInElement(city_dropdown, "Agra"));
		
		
		
		Select city = new Select(city_dropdown);
		city.selectByVisibleText("Hyderabad");
		
		
		
		driver.findElement(By.cssSelector("[type='checkbox']")).click();
		
		/*
		Thread.sleep(Duration.ofSeconds(2));
		
		driver.navigate().back();
		
		Thread.sleep(Duration.ofSeconds(2));
		
		driver.navigate().forward();
		
		Thread.sleep(Duration.ofSeconds(2));
		
		driver.navigate().refresh();
		Thread.sleep(Duration.ofSeconds(2));
		
		driver.navigate().to("https://www.saucedemo.com/");

	*/
	}

	
	@Test(enabled=false)
	public void validate_login_functionality() {

		WebElement username = driver.findElement(By.id("login1"));

		username.sendKeys("testuser");

		driver.findElement(By.name("passwd")).sendKeys("pass2344");
		
		System.out.println(driver.findElement(By.id("remember")).isSelected()); //true
		
		driver.findElement(By.id("remember")).click();
		
		System.out.println(driver.findElement(By.id("remember")).isSelected()); //false
		
		System.out.println(driver.findElement(By.cssSelector("[for='remember']")).isDisplayed());  //true

		 System.out.println(driver.findElement(By.className("signin-btn")).isEnabled()); //true
		 
		 Assert.assertEquals(driver.findElement(By.className("signin-btn")).isEnabled(), true);
		 
		 driver.findElement(By.className("signin-btn")).click();
		 
		 

	}

}
