package org.wipro.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleCalendars {

	WebDriver driver;

	@Test(enabled=false)
	public void calendar_textbox() {
		
		driver = new ChromeDriver(); // launch the browser

		driver.get("https://practice-automation.com/calendars/");

		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[contains(@name,'selectorenteradate')]")).sendKeys("1990-08-03");
		driver.findElement(By.xpath("//button[contains(@aria-label,'Fri Aug 03 1990')]")).click();
	}
	
	@Test
	public void calendar_icon() throws Exception {
		
		driver = new ChromeDriver(); // launch the browser

		driver.get("https://www.agoda.com/");

		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("[data-selenium='checkInText']")).click();
		
		Thread.sleep(Duration.ofSeconds(2));
		
		driver.findElement(By.cssSelector("[data-selenium-date='2026-09-04']")).click();
		
		driver.findElement(By.cssSelector("[data-selenium-date='2026-09-06']")).click();
		
		
	}

}
