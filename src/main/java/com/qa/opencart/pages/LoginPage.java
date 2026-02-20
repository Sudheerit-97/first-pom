package com.qa.opencart.pages;

import org.jspecify.annotations.Nullable;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.util.ElementUtil;

public class LoginPage {
    private WebDriver driver; 
    private ElementUtil eleutil; 
    
	private By EmailId= By.id("input-email"); 
	private By pass = By.id("input-password"); 
	private By loginButton = By.xpath("//input[@value='Login']"); 
	private By forgotLink= By.linkText("Forgotten Password"); 
	private By regsiterLink = By.linkText("Register"); 
	
	public LoginPage(WebDriver driver) {
		  this.driver= driver; 
		  eleutil = new ElementUtil(driver); 
	  }
	
	public String getLooginPagetitle () {
		
		
		String loginTitle= eleutil.waitForTitleIs(AppConstants.LOGIN_PAGE_TITLE, 5);
		System.out.println("page tittle :"+loginTitle);
		return loginTitle; 
	}
	public String getCurrentLoginPageURLL() {
		String url = eleutil.waitForURLContains(AppConstants.LOGIN_PAGE_URL_FRACTION, 5);
		System.out.println("login page current URL: "+url);
		return url;
	}
	public boolean ForgotPasswordisExist() {
		return eleutil.isElementDisplayed(forgotLink);
	} 
	
	public AccountPage doLogin(String username, String password) {
	    System.out.println("user creds :" + username + ": " + password);
	    eleutil.waitForElementPresence(EmailId, 5).sendKeys(username);
	    eleutil.doSendKeys(pass, password);
	    eleutil.doClick(loginButton);
	    return new AccountPage(driver);
	}
	public RegistrationPage navigateToRegistration() {
		eleutil.waitForElementVisible(regsiterLink, 5).click();
		return new RegistrationPage(driver);
	}
	
	}

  