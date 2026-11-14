package autotest.testcases;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import autocom.common.CommonPage;
import autocom.constant.KeywordConstant;
import autotest.pages.LoginPage;

public class RiseTestcases extends CommonPage {

	@Test
	public void TC01_LoginSuccess() {
		LoginPage login = new LoginPage(driver);
		login.login(KeywordConstant.usernameRise, KeywordConstant.passwordRise);
		pause(3);
	}

	@BeforeTest
	public void startBrowser() {
		driver = this.startBrower(KeywordConstant.urlRise, KeywordConstant.BROWSER);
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

