package autotest.pages;

import java.time.Duration;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import autocom.common.CommonPage;
import autocom.constant.KeywordConstant;

public class LoginPage extends CommonPage {

	public static final String SIGN_IN_URL = "https://rise.fairsketch.com/index.php/signin?from_demo=1";

	@FindBy(id = "email")
	private WebElement email;

	@FindBy(id = "password")
	private WebElement passwordField;

	@FindBy(xpath = "//form[@id='signin-form']//button[@type='submit']")
	private WebElement button;

	@FindBy(xpath = "//ul[@id='sidebar-menu']//span[normalize-space()='Dashboard']")
	private WebElement menuDashboard;

	@FindBy(xpath = "//div[contains(@class,'alert-danger') or @role='alert']")
	private WebElement alertErrorMessage;

	@FindBy(id = "user-dropdown")
	private WebElement avatarDropdown;

	@FindBy(xpath = "//a[contains(@href,'sign_out') or normalize-space()='Sign Out']")
	private WebElement btnSignOut;

	@FindBy(xpath = "//a[contains(@data-bs-target, 'clients_list')]")
	private WebElement clientsListTab;

	public LoginPage() {
	}

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	protected WebDriverWait getWait() {
		return new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	@Test
	public void testLogin() {
		this.loginSuccess();

		addCookies();
		pause(1);
		driver.navigate().to("https://rise.fairsketch.com/index.php/clients");

		((JavascriptExecutor) driver).executeScript(
				"arguments[0].click();",
				clientsListTab);

		pause(2);
	}

	/**
	 * Hàm đăng nhập dùng chung với email và password truyền vào.
	 */
	public void login(String username, String password) {
		WebDriverWait wait = getWait();
		wait.until(ExpectedConditions.visibilityOf(email));
		wait.until(ExpectedConditions.visibilityOf(passwordField));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].value='';", email);
		js.executeScript("arguments[0].value='';", passwordField);

		js.executeScript("arguments[0].value=arguments[1];", email, username);
		js.executeScript("arguments[0].value=arguments[1];", passwordField, password);

		wait.until(ExpectedConditions.elementToBeClickable(button)).click();
	}

	/**
	 * Hàm đăng nhập thành công chuẩn để các Page khác (VD: ClientPage) kế thừa và
	 * tái sử dụng.
	 */
	public void loginSuccess() {
		this.login(KeywordConstant.usernameRise, KeywordConstant.passwordRise);
	}

	/**
	 * Đăng nhập thất bại và trả về nội dung thông báo lỗi hiển thị trên màn hình.
	 */
	public String loginFailAndGetMessage(String username, String password) {
		this.login(username, password);
		return this.getErrorMessage();
	}

	public String getErrorMessage() {
		return getWait().until(ExpectedConditions.visibilityOf(alertErrorMessage)).getText().trim();
	}

	public void logout() {
		WebDriverWait wait = getWait();
		wait.until(ExpectedConditions.elementToBeClickable(avatarDropdown)).click();
		wait.until(ExpectedConditions.elementToBeClickable(btnSignOut)).click();
	}

	public void resetToSignInPage() {
		driver.manage().deleteAllCookies();
		driver.get(SIGN_IN_URL);
		getWait().until(ExpectedConditions.visibilityOf(email));
	}

	public boolean isDashboardDisplayed() {
		try {
			return getWait().until(ExpectedConditions.visibilityOf(menuDashboard)).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}

	public boolean isSignInButtonDisplayed() {
		try {
			return getWait().until(ExpectedConditions.visibilityOf(button)).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}

	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}

	private void clearAll() {
		email.clear();
		passwordField.clear();
	}

	public void addCookies() {
		try {
			Cookie cookie = new Cookie.Builder("ci_session", "5928a498b6659e2e89f430fa55d4a0a4")
					.isHttpOnly(true)
					.isSecure(false)
					.build();
			driver.manage().addCookie(cookie);
			System.out.println("Add cookie thành công: " + cookie.getName());
		} catch (Exception e) {
			System.err.println("Lỗi khi thêm cookie trong addCookies(): " + e.getMessage());
			e.printStackTrace();
		}
	}

	@BeforeTest
	public void startBrowser() {
		driver = this.startBrower(SIGN_IN_URL, "chrome");
		PageFactory.initElements(driver, this);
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
