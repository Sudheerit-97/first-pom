package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class SearchResultsTest extends BaseTest {
	
	
	@BeforeClass
	public void searchResultssetup() {
		accountPage= loginpage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
	}
	@DataProvider
	public Object[][] getProductCountData() {
		return new Object[][] {
			{"macbook", 3},
			{"imac", 1},
			{"samsung", 2}
		};
	}
	
	@Test(dataProvider="getProductCountData")
	public void searchResultsCountTest(String searchKey, int productCount) {
		searchResult=accountPage.doSearch(searchKey);
		Assert.assertEquals(searchResult.getSearchProductCount(), productCount);
		
		
	}
	
//	  @Test(dataProvider="getProductCountData") // public void
//	 public void searchResultsTest(int productCount) { //
//	 Assert.assertEquals(searchResult.getSearchProductCount(),productCount); //
//	 	
//	}
}
