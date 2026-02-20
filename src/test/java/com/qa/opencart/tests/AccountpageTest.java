package com.qa.opencart.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.pages.LoginPage;

public class AccountpageTest extends BaseTest {
	@BeforeClass
	public void accSetup() {
		accountPage= loginpage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
		
		
	}
	
	
	@Test
	public void getAccountPageTitleTest() {
		String actTittle= accountPage.getAccountPagetitle(); 
		Assert.assertEquals(actTittle, AppConstants.ACCOUNT_PAGE_TITLE);
	}
	@Test
	
	public void getAccountURLTest() {
	    String actURL = accountPage.getCurrentAccountPageURL();
	    Assert.assertTrue(actURL.contains(AppConstants.ACCOUNT_PAGE_URL_FRACTION));
	}
	@Test
	public void isLogoutExistTest() {
		Assert.assertTrue(accountPage.isLogoutLinkExist());
	}
	@Test
	public void isMYAccountExistTest() {
		Assert.assertTrue(accountPage.isMyaccountLinkExist());
	}
	@Test 
	public void headerTest() {
		 
	List <String >actHeaders= accountPage.headersList();
	System.out.println(actHeaders);
//	softAssert.assertTrue(actHeaders.contains("My Account"));
//    softAssert.assertTrue(actHeaders.contains("My Orders"));
//    softAssert.assertTrue(actHeaders.contains("My Affiliate Account"));
//    softAssert.assertTrue(actHeaders.contains("Newsletter"));
//    
//    softAssert.assertAll();
	}
	@Test
	public void searchClickTest() {
		accountPage.doSearch("macbook");
	}
	
 
}
