package com.qa.opencart.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.pages.LoginPage;

public class LoginPageTest extends BaseTest {

	
	@Test(priority = 1)
	public void loginPageNavigationTest() {
		loginPage = homePage.navigateToLoginPage();
		String actulaLoginPageTItle = loginPage.getLoginPageTitle();
		System.out.println(actulaLoginPageTItle);
		Assert.assertEquals(actulaLoginPageTItle, AppConstants.LOGIN_PAGE_TITLE);
		
	}
	
	@Test(priority = 2)
	public void forgotPasswordLinkExistsTest() {
		
		Assert.assertTrue(loginPage.forgotPasswordLinkExists(), "Forgot Password Link Exists");
	}
	
	@Test(priority = 3)
	public void appLoginTest() {
		
		Assert.assertTrue(loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim()));
	}
	
}
