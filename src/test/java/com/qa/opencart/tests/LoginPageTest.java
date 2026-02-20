package com.qa.opencart.tests;

import org.testng.Assert;



import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.pages.AccountPage;

public class LoginPageTest extends BaseTest {
	@Test(priority =1)
	public void loginPageTittleTest() {
	String actTittle= 	loginpage.getLooginPagetitle();
	Assert.assertEquals(actTittle, AppConstants.LOGIN_PAGE_TITLE);
	}
	
	@Test(priority =2)
	public void loginPageURLTest() {
		String actUrl = loginpage.getCurrentLoginPageURLL();
		Assert.assertTrue(actUrl.contains(AppConstants.LOGIN_PAGE_URL_FRACTION));
	}
	@Test(priority =3)
	public void forgotPwdLinkExist() {
		Assert.assertTrue(loginpage.ForgotPasswordisExist());
	}
	@Test(priority =4)
	public void loginPageTest() {
		AccountPage accountPage= loginpage.doLogin("97sudheer11@gmail.com", "Sudheer@92");
		String actTitle = accountPage.getAccountPagetitle();
	    Assert.assertEquals(actTitle, AppConstants.ACCOUNT_PAGE_TITLE);
	}

}
