package autotest.pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import autocom.common.CommonPage;
import autocom.constant.KeywordConstant;

public class Session17 extends CommonPage {

	public void getWindowHandles() {
		
		String frsWd = driver.getWindowHandle();
		driver.findElement(By.linkText("Click Here")).click();
		
		String currentWD = driver.getWindowHandle();
		driver.switchTo().window(frsWd).getCurrentUrl();
		driver.findElement(By.linkText("Click Here")).click();
		Set<String> setA = driver.getWindowHandles();
		String lastWindow = "";
		for(String a : setA) {
			System.out.println(a);
			lastWindow = a;
		}
		
		String url = driver.switchTo().window(lastWindow).getCurrentUrl();
		System.out.println(url);
	//	url = driver.switchTo().window(frsWd).getCurrentUrl();
		driver.switchTo().defaultContent();
		System.out.println(url);
		pause(10);
	}
	
	// @Test
	// public void handleIframeKH() {
	// 	// List<WebElement> lstIframe = driver.findElements(By.xpath("//iframe"));
	// 	// int size = lstIframe.size();
	// 	// for(int i = 0; i < size; i++) {
	// 	// 	driver.switchTo().frame(i);
	// 	// 	System.out.println(driver.findElements(By.xpath("//button[contains(text(),'Gửi ngay')]")).size());
	// 	// 	driver.switchTo().defaultContent();
	// 	// }
	// 	this.scrollToElement("(//iframe[@title='Khách hàng'])[1]");
	// 	driver.switchTo().frame(driver.findElement(By.xpath("(//iframe[@title='Khách hàng'])[1]")));
		
	// 	driver.findElement(By.xpath("//input[@id = 'name']")).sendKeys("test");
	// 	driver.findElement(By.xpath("//input[@id = 'phone_number']")).sendKeys("0999838373");
	// 	driver.findElement(By.xpath("//input[@id = 'email']")).sendKeys("lucy@yopmail.com");
	// 	this.jsClick("//button[contains(text(), 'Gửi ngay')]");
	// 	driver.switchTo().defaultContent();
	// }
    @Test
	public void handleIframeKH2() {
		this.scrollToElement("(//iframe[@title='Khách hàng'])[2]");
		driver.switchTo().frame(driver.findElement(By.xpath("(//iframe[@title='Khách hàng'])[2]")));
		
		driver.findElement(By.xpath("//input[@id = 'name']")).sendKeys("test");
		driver.findElement(By.xpath("//input[@id = 'phone_number']")).sendKeys("0999838373");
		driver.findElement(By.xpath("//input[@id = 'email']")).sendKeys("lucy@yopmail.com");
		this.jsClick("//button[contains(text(), 'Gửi ngay')]");
		driver.switchTo().defaultContent();
	}
	
	
	@BeforeTest
	public void startBrowser() {
		driver = this.startBrower("https://codestar.vn/", KeywordConstant.BROWSER);
		
		// driver = this.startBrower("https://demo.guru99.com/popup.php", KeywordConstant.BROWSER);
	}
	
	@AfterTest
	public void closeBrowser() {
		this.closeBrowser(driver);
		
	}

}
