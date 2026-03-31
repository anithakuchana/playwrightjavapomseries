package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	
	private Page page;
	
	
	//1.  String locators _Obeject Repository
	private String emailId = "#input-email";
	private String password = "//input[@id='input-password']";
	private String loginButton = "//input[@value='Login']";
	private String forgotPwd = "//div[@class='form-group']//a[normalize-space()='Forgotten Password']";
	private String logoutlink = "//a[@class='list-group-item'][normalize-space()='Logout']";

	//2. Page Constructor
	public LoginPage(Page page) {
		this.page = page;
	}
	
	public String getLoginPageTitle() {
		return  page.title();
	
	}
	
	public Boolean forgotPasswordLinkExists() {
		return page.isVisible(forgotPwd);
		
	}
	
	public Boolean doLogin(String appUserName, String appPassword) {
		System.out.println("App Credetnials are :"+ appUserName + " : "+ appPassword);
		page.fill(emailId, appUserName);
		page.fill(password, appPassword);
		page.click(loginButton);
		if(page.isVisible(logoutlink)) {
			System.out.println("User is logged in sucessfully...");
			return true;
		}
		return false;
		
	}
	
	
}
