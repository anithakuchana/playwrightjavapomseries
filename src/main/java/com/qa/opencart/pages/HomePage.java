package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {
	
	private Page page;
	
	
	//1. String locators _Obeject Repository
	
	private String search = "input[name = 'search']";
	private String searchIcon = "div#search button";
	private String searchPageHeader = "div#content h1";
	private String loginLink = "a:text('Login')";
	private String myAccountLink = "//span[normalize-space()='My Account']";
	
	
	
	//2. page constructor 
	
	public HomePage(Page page)
	{
		this.page = page;
	}
	
	
	//3. Page Action Methods
	
	public String getHomePageTitle() {
		String pageTitle= page.title();
		System.out.println("Home Page Title is :"+pageTitle);
		return pageTitle;
	}
	
	public String getHomePageUrl() {
		String homePageUrl= page.url();
		System.out.println("Home Page Url is:"+ homePageUrl);
		return homePageUrl;
	}
	
	public String doSearch(String productName) {
		page.fill(search, productName);
		page.click(searchIcon);
		String searchHeader = page.textContent(searchPageHeader);
		System.out.println("Search Page Header is:"+ searchHeader);
		return searchHeader;
	}
	
	
	public LoginPage navigateToLoginPage() {
		page.click(myAccountLink);
		page.click(loginLink);
		return new LoginPage(page);
	}
	

}
