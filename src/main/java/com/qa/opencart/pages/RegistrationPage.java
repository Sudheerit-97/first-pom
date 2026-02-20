package com.qa.opencart.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.util.ElementUtil;

public class RegistrationPage {
	private WebDriver driver;
	private ElementUtil eleutil;

	private By firstName= By.id("input-firstname"); 
	private By lastName=  By.id("input-lastname");
	private By email= By.id("input-email"); 
	private By telephone = By.id("input-telephone"); 
	private By password = By.id("input-password"); 
	private By confirmPassword= By.id("input-confirm"); 
	
	private By SubsCribeYes= By.xpath("//label[@class='radio-inline']/input[@type= 'radio' and @value='1']"); 
	private By SubsCribeNo= By.xpath("//label[@class='radio-inline']/input[@type= 'radio' and @value='0']"); 
	private By checkBox= By.xpath("//*[@id=\"content\"]/form/div/div/input[1]"); 
	private By clickContinue = By.cssSelector("#content > form > div > div > input.btn.btn-primary");
	private By successMessage= By.tagName("h1"); 
	
	private By logout = By.linkText("Logout"); 
	private By register = By.linkText("Register"); 
	
	public RegistrationPage(WebDriver driver) {
		this.driver = driver;
		eleutil = new ElementUtil(driver);
	}
	
	public boolean userRegister(String firstName, String lastName, String email, String telephone, String password, String confirmPassword ,String SubsCribe ) {
		eleutil.waitForElementVisible(this.firstName, 10).sendKeys(firstName);
		eleutil.doSendKeys(this.lastName, lastName);
		eleutil.doSendKeys(this.email, email);
		eleutil.doSendKeys(this.telephone, telephone);
		eleutil.doSendKeys(this.password, password);
		eleutil.doSendKeys(this.confirmPassword, confirmPassword);
		
		if(SubsCribe.equalsIgnoreCase("yes")) {
			eleutil.doClick(SubsCribeYes);
		}
		else {
			eleutil.doClick(SubsCribeNo);
		}
		eleutil.doClick(checkBox);
		eleutil.doClick(clickContinue);
		String registrationSuccess= eleutil.waitForElementVisible(successMessage, 5).getText(); 
		System.out.println(registrationSuccess);
		if(registrationSuccess.equals(AppConstants.REGISTRATION_SUCCESS_DONE)) {
			eleutil.doClick(logout);
			eleutil.doClick(register);
			return true;
		}
		return false;
        		
	
	}

}
