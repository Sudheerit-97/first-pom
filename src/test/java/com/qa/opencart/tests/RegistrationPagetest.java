package com.qa.opencart.tests;

import org.testng.Assert;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.util.ExcelUtil;
import com.qa.opencart.util.StringUtil;

public class RegistrationPagetest  extends BaseTest{
	
	@BeforeClass 
	public void registrationPageSetup() {
		registrationPage=	loginpage.navigateToRegistration();
	}
	
	@DataProvider
	public Object[][] registrationTestData() {
		return new Object[][] {
				{"Tanya","mishra","6394307137","tanya@123","tanya@123","yes"},
				{"Sudheer","shukla","7065903795","sudh@123","sudh@123","yes"},
				{"narottam","chahar","9711822192","chahr@123","chahr@123","yes"}
		};
	}
	@DataProvider
	public Object[][] dataWithExcel() {
		return ExcelUtil.getTestData(AppConstants.REGISTERATION_SHEET_NAME);
	} 
	
	@Test(dataProvider= "registrationTestData")
	public void registrationTest(String firstName, String lastName,String telephone,String password,String conPassword,String subscribe) {
		Assert.assertTrue(registrationPage.userRegister(firstName,lastName, StringUtil.getRandomEmailid(),telephone,password,conPassword,subscribe));
	}

}
