package autotest.pages;

import org.openqa.selenium.By;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import autocom.common.CommonPage;

public class PracticePage extends CommonPage {

	@Test
	public void HomePage() {
//		driver.findElement(By.name("email")).clear();
		driver.findElement(By.name("email")).sendKeys("Lucy");
		
//		driver.findElement(By.name("Password")).clear();
		driver.findElement(By.name("Password")).sendKeys("Abc@123");
		
//		driver.findElement(By.name("company")).clear();
		driver.findElement(By.name("company")).sendKeys("CellphoneS");
		
		
//		driver.findElement(By.name("mobile number")).clear();
		driver.findElement(By.name("mobile number")).sendKeys("012324343");
		
//		driver.findElement(By.xpath("//label[contains(text(), 'Country')]//input")).clear();
		driver.findElement(By.xpath("//label[contains(text(), 'Country')]//input")).sendKeys("Vietnam");
		
//		driver.findElement(By.xpath("//button[@value='Submit']")).click();
		
		driver.findElement(By.linkText("SelectorsHub Youtube Channel")).click();
		
		pause(10);
	}
	
	
	@BeforeTest
	public void startBrowser() {
		driver = this.startBrower("https://selectorshub.com/xpath-practice-page/", "chrome");		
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
