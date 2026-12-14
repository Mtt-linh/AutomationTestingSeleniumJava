package autotest.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import autocom.common.CommonPage;
import autocom.constant.KeywordConstant;
import autotest.pages.LoginPage;

public class LoginTestcases extends CommonPage {

	private static final String WRONG_EMAIL = "wrongemail@demo.com";
	private static final String WRONG_PASSWORD = "wrongPassword123";

	private LoginPage loginPage;

	@BeforeTest
	public void startBrowser() {
		driver = this.startBrower(LoginPage.SIGN_IN_URL, KeywordConstant.BROWSER);
		loginPage = new LoginPage(driver);
		this.initDataTest();
	}

	@BeforeMethod
	public void resetToSignInPage() {
		loginPage.resetToSignInPage();
	}

	private void initDataTest() {
		System.out.println("Start...");
	}

	@AfterTest
	public void closeBrowser() {
		if (driver != null) {
			this.closeBrowser(driver);
		}
	}

	@Test(priority = 1, description = "Case 1: Login thành công")
	public void TC01_LoginSuccess() {
		loginPage.loginSuccess();
		loginPage.addCookies();
//		pause(10);
		driver.navigate().refresh();
		Assert.assertTrue(loginPage.isDashboardDisplayed(),
				"Login thất bại: Không hiển thị menu Dashboard!");
		Assert.assertTrue(loginPage.getCurrentUrl().contains("dashboard"),
				"Login thất bại: URL không chuyển sang trang Dashboard!");
	}

	@Test(priority = 2, description = "Case 2a: Login thất bại do sai email và trả về thông báo lỗi")
	public void TC02_LoginFail_WrongEmail() {
		String actualMessage = loginPage.loginFailAndGetMessage(WRONG_EMAIL, KeywordConstant.passwordRise);
		System.out.println("Thông báo lỗi (sai email): " + actualMessage);

		Assert.assertFalse(actualMessage.isEmpty(), "Không hiển thị thông báo lỗi!");
		Assert.assertTrue(actualMessage.contains("Authentication failed!"),
				"Sai nội dung thông báo lỗi! Thực tế: " + actualMessage);
		Assert.assertTrue(loginPage.getCurrentUrl().contains("signin"),
				"Hệ thống không giữ ở lại trang Sign in!");
	}

	@Test(priority = 3, description = "Case 2b: Login thất bại do sai password và trả về thông báo lỗi")
	public void TC03_LoginFail_WrongPassword() {
		String actualMessage = loginPage.loginFailAndGetMessage(KeywordConstant.usernameRise, WRONG_PASSWORD);
		System.out.println("Thông báo lỗi (sai password): " + actualMessage);

		Assert.assertFalse(actualMessage.isEmpty(), "Không hiển thị thông báo lỗi!");
		Assert.assertTrue(actualMessage.contains("Authentication failed!"),
				"Sai nội dung thông báo lỗi! Thực tế: " + actualMessage);
		Assert.assertTrue(loginPage.getCurrentUrl().contains("signin"),
				"Hệ thống không giữ ở lại trang Sign in!");
	}

	@Test(priority = 4, description = "Case 2c: Login thất bại do sai cả email và password và trả về thông báo lỗi")
	public void TC04_LoginFail_WrongEmailAndPassword() {
		String actualMessage = loginPage.loginFailAndGetMessage(WRONG_EMAIL, WRONG_PASSWORD);
		System.out.println("Thông báo lỗi (sai cả email và password): " + actualMessage);

		Assert.assertFalse(actualMessage.isEmpty(), "Không hiển thị thông báo lỗi!");
		Assert.assertTrue(actualMessage.contains("Authentication failed!"),
				"Sai nội dung thông báo lỗi! Thực tế: " + actualMessage);
		Assert.assertTrue(loginPage.getCurrentUrl().contains("signin"),
				"Hệ thống không giữ ở lại trang Sign in!");
	}

	@Test(priority = 5, description = "Case 3: Logout thành công")
	public void TC05_Logout() {
		// Bước 1: Đăng nhập thành công trước
		loginPage.loginSuccess();
		loginPage.addCookies();
//		pause(10);
		driver.navigate().refresh();
		Assert.assertTrue(loginPage.isDashboardDisplayed(),
				"Chưa đăng nhập thành công nên không thể thực hiện Logout!");

		// Bước 2: Click Avatar góc trên phải -> Click Sign Out
		loginPage.logout();

		// Bước 3: Verify quay lại màn hình Sign in
		Assert.assertTrue(loginPage.isSignInButtonDisplayed(),
				"Logout thất bại: Không quay về màn hình Sign in!");
		Assert.assertTrue(loginPage.getCurrentUrl().contains("signin"),
				"Logout thất bại: URL không chuyển về trang Sign in!");
	}
}
