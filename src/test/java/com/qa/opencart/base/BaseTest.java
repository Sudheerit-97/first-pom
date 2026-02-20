package com.qa.opencart.base;


import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.asserts.SoftAssert;

import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.AccountPage;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.pages.ProductInfoPage;
import com.qa.opencart.pages.RegistrationPage;
import com.qa.opencart.pages.searchResultsPage;
import com.qa.opencart.tests.SearchResultsTest;

public class BaseTest {
	WebDriver driver; 
	protected Properties prop;
	DriverFactory df; 
	protected LoginPage loginpage; 
	protected AccountPage accountPage;
	protected RegistrationPage registrationPage; 
	protected searchResultsPage searchResult;
	protected ProductInfoPage  productInfopage; 
	protected SoftAssert softassert;
	
	
	
	@BeforeTest
	public void setup() {
		df= new DriverFactory(); 
		
		prop= df.initProp();
		
		driver= df.initDriver(prop);
		
		
		loginpage= new LoginPage(driver);
		softassert= new SoftAssert();
		
		
		}
	
	@AfterTest
	public void tearDown() {
	driver.quit();
	
	}
	

}
