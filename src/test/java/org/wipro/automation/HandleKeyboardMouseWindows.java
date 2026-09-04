package org.wipro.automation;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.reporters.jq.Main;

public class HandleKeyboardMouseWindows
{
	
	@Test
	public void handleFrames() throws Exception {

		
		
        // Launch Chrome browser
        WebDriver driver = new EdgeDriver();

        // Open application
        driver.get("https://demoqa.com/frames");
        
        driver.manage().window().maximize();
        
        System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
        
        driver.switchTo().frame("frame1");
        
        System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
        
        driver.switchTo().defaultContent();
        
        System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
        
        CaptureScreenshot.test_evidence(driver,"handleFrames");
     
	}
	
	@Test(enabled=true)
	public void handleAlert() throws Exception {

		
		
        // Launch Chrome browser
        WebDriver driver = new EdgeDriver();

        // Open application
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        
        // Maximize browser
        driver.manage().window().maximize();
        
        driver.findElement(By.className("signin-btn")).click();
        
        Thread.sleep(5000);
        
        driver.switchTo().alert().accept();
        
        CaptureScreenshot.test_evidence(driver,"handleAlert");
        
	}

	@Test(enabled=false)
	public void handleMouse() throws Exception {

		
		
        // Launch Chrome browser
        WebDriver driver = new EdgeDriver();

        // Open application
        driver.get("https://www.rediff.com/");
        
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        
        // Maximize browser
        driver.manage().window().maximize();
        
        Actions act = new Actions(driver);
        
       act.moveToElement(driver.findElement(By.xpath("//button[text()='Payments']"))).perform();
        
       List<WebElement> repaymentlist = driver.findElements(By.xpath("//a[text()='Loan Repayment']"));
        
     //   repaymentlist.get(0).click();
        
       act.click(driver.findElement(By.xpath("//a[text()='Loan Repayment']"))).perform();
       
       //two widnows
       
       System.out.println(driver.getTitle());
       
       
       Set<String> windowsid = driver.getWindowHandles();
       System.out.println(windowsid);
       
       Iterator<String> itr = windowsid.iterator();
       
       String win1 = itr.next();
       String win2 = itr.next();
       
       driver.switchTo().window(win2);
       
      
       
       driver.findElement(By.cssSelector("[type='tel']")).sendKeys("7799601919");
       
       driver.switchTo().window(win1);
      
        
      //  WebElement src = driver.findElement(By.id("draggable"));
      //  WebElement tgt = driver.findElement(By.id("droppable"));
        
        //act.dragAndDrop(src, tgt).perform();
        
      //  act.scrollToElement(driver.findElement(By.xpath("//a[text()='Terms of Service']"))).perform();
    
	}
        
	@Test(enabled=false)
	public void handleKeyboard() throws Exception {

		
		
        // Launch Chrome browser
        WebDriver driver = new EdgeDriver();

        // Open application
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        
        // Maximize browser
        driver.manage().window().maximize();
        
        Actions act = new Actions(driver);
        
        act.sendKeys("TestUser").perform();
        
        Thread.sleep(Duration.ofSeconds(5));
        
        act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).perform();
        
        act.sendKeys(Keys.TAB).perform();
        
        act.sendKeys("pass1234").perform();
        
       // act.sendKeys(Keys.ENTER).perform();
        
       // act.sendKeys(Keys.PAGE_DOWN).perform();
        
        
        
       
    }
	
	 static void main(String[] args) {
		
	}
	
}
