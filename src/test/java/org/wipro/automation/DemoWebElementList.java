package org.wipro.automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoWebElementList
{

	@Test
	public void weblementlist() {

		//1-10
		for(int i=1; i<11; i++)
		{
			System.out.println(i);
		}
		
		
        // Launch Chrome browser
        WebDriver driver = new EdgeDriver();

        // Open application
        driver.get("https://www.saucedemo.com/");
        
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        
        // Maximize browser
        driver.manage().window().maximize();
        
        String actURL = driver.getCurrentUrl();
        
        Assert.assertEquals(actURL, "https://www.saucedemo.com/");  //we are in login page

     
        
        String SwagLabs_text =  driver.findElement(By.cssSelector("[class='login_logo']")).getText();
        
        Assert.assertEquals(SwagLabs_text, "Swag Labs");

        // Enter username
        WebElement username_textbox = driver.findElement(By.id("user-name"));
        
        String username_text = username_textbox.getAttribute("placeholder");
        
        Assert.assertEquals(username_text, "Username");
        
        username_textbox.sendKeys("standard_user");

        // Enter password
        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        // Click Login button
        WebElement login_button = driver.findElement(By.id("login-button"));
        
        String login = login_button.getAttribute("value");
        
        System.out.println(login_button.getLocation());
        
        System.out.println(driver.getPageSource());
        
        Assert.assertEquals(login, "Login");
        
        login_button.click();

        
        //String expURL = "https://www.saucedemo.com/inventory.html";
        
       // String actURL_afterlogin=driver.getCurrentUrl();
        
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");  //we logged in successfully
        
        List<WebElement> productlist = driver.findElements(By.cssSelector("[class='inventory_item_name ']"));
        
        //java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 0
        
        System.out.println(productlist.size());  //6
        
        //System.out.println(productlist.get(1).getText());
        
        for(WebElement product: productlist)
        {
        	System.out.println(product.getText());
        }
        
       productlist.get(2).click(); //second product
        
        // Close browser
        //driver.quit();
    }
	
}
