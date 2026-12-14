package autotest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import autocom.common.CommonPage;

public class LoginPage extends CommonPage {

	public LoginPage() {
	}

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	@Test
	public void testLogin() {
		this.login("admin@demo.com", "riseDemo");
		
		addCookies();
		pause(1);
		driver.navigate().to("https://rise.fairsketch.com/index.php/clients");
		
		((JavascriptExecutor) driver).executeScript(
			    "arguments[0].click();",
			    driver.findElement(By.xpath("//a[contains(@data-bs-target, 'clients_list')]")));
		
		pause(2);
	}
	

	public void login(String username, String password) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement email = driver.findElement(By.id("email"));
		WebElement passwordField = driver.findElement(By.id("password"));
		WebElement button = driver.findElement(By.xpath("//button"));
		
		js.executeScript("arguments[0].value='';", email);
		js.executeScript("arguments[0].value='';", passwordField);
		
		
		js.executeScript("arguments[0].value=arguments[1];", email, username);
		js.executeScript("arguments[0].value=arguments[1];", passwordField, password);
		
//		js.executeScript("arguments[0].click();", button);
		this.waitForElementClickable(By.xpath("//button")).click();
	}
	
	private void clearAll() {
		driver.findElement(By.id("email")).clear();
		driver.findElement(By.id("password")).clear();		
	}
	
	private void addCookies() {		 
		 Cookie cookie = new Cookie.Builder("ci_session", "f2352419ff0dbc90a9a7e265ddc9c50f")
	                .isHttpOnly(true)
	                .isSecure(false)
	                .build();
		 driver.manage().addCookie(cookie);
	}
	
	
	
	@BeforeTest
	public void startBrowser() {
		driver = this.startBrower("https://rise.fairsketch.com/index.php/signin?from_demo=1", "chrome");		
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

