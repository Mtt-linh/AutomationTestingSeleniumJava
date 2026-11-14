package autotest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import autocom.common.CommonPage;

public class LoginPage extends CommonPage {

	@Test
	public void login() {
		driver.findElement(By.id("email")).clear();
		driver.findElement(By.id("email")).sendKeys("admin@demo.com");
		
		driver.findElement(By.id("password")).clear();
		driver.findElement(By.id("password")).sendKeys("riseDemo");
		
//		driver.findElement(By.className("btn-primary")).click();
//		driver.findElement(By.xpath("//button")).click();
//		driver.findElement(By.tagName("button")).click();
//		driver.findElement(By.linkText("Forgot")).click();
		driver.findElement(By.linkText("Sign up")).click();
		pause(10);
	}
	
	
	@BeforeTest
	public void startBrowser() {
		driver = this.startBrower("https://rise.fairsketch.com/signin", "chrome");		
		this.initDataTest();
	}
	private void initDataTest() {
		System.out.println("Start...");
	}
	
	@AfterTest
	public void closeBrowser() {
		this.closeBrowser(driver);
		
	}
	
}

