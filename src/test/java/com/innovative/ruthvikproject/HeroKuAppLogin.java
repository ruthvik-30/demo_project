package com.innovative.ruthvikproject;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.testng.Assert.assertTrue;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HeroKuAppLogin 
{
	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		// Automatically download correct ChromeDriver
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        
        options.addArguments("--headless");               // run without GUI on the target platform
        options.addArguments("--no-sandbox");             // required in Docker/WSL
        options.addArguments("--disable-dev-shm-usage");  // prevent crashes on small /dev/shm        
        
        driver = new ChromeDriver(options);  //create ChromeDriver instance with options
	}
	
	@Test
	public void verifyScessfulLogin()
	{
		driver.get("https://the-internet.herokuapp.com/login");
		driver.findElement(By.id("username")).sendKeys("tomsmith");
		driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.xpath("//*[@id=\"login\"]/button")).click();
		
		String actualMessage = driver.findElement(By.id("flash")).getText();
		String expectedMessage = "You logged into a secure area!";
		
		//Assert.assertTrue(actualMessage.contains(expectedMessage), "Login failed. Expected message not found.");
		assertTrue(actualMessage.contains(expectedMessage), "Title is incorrect");
		
		System.out.println("Today's date is: " + new java.util.Date());
        System.out.println("Ruthvik swathi");
        System.out.println("Our New Test Case....");
        System.out.println("Page title: " + driver.getTitle());
        
        if(actualMessage.contains(expectedMessage))
        {
			System.out.println("Test Passed");
		}
        else
        {
			System.out.println("Test Failed");
		}
	}
	
	@AfterTest
	public void tearDown()
	{
		driver.close();
	}

}
