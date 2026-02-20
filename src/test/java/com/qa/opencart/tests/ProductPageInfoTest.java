package com.qa.opencart.tests;

import java.util.Map;


import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class ProductPageInfoTest extends BaseTest {
	
	@BeforeClass
	public void accSetup() {
		accountPage= loginpage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
		
		
	}
	@DataProvider
	public Object[][] getProductsearchData() {
		return new Object[][] {
			{"macbook", "MacBook Pro"},
			{"imac", "iMac"},
			{"samsung", "Samsung SyncMaster 941BW"},
			{"samsung", "Samsung Galaxy Tab 10.1"}
		};
	}
	@Test(dataProvider="getProductsearchData")
	public void productHeaderTest(String searchKey, String productName) {
		searchResult=accountPage.doSearch(searchKey);
		productInfopage= searchResult.selectProduct(productName);
		Assert.assertEquals(productInfopage.getProductHeader(), productName);
		}
	
	@DataProvider
	public Object[][] getProductImagesData() {
		return new Object[][] {
			{"macbook", "MacBook Pro", 4},
			{"imac", "iMac", 3},
			{"samsung", "Samsung SyncMaster 941BW",1},
			{"samsung", "Samsung Galaxy Tab 10.1", 7}
		};
	}
	@Test(dataProvider="getProductImagesData")
	public void imageCountTest(String searchKey, String productName, int imagesCount) {
		searchResult=accountPage.doSearch(searchKey);
		productInfopage= searchResult.selectProduct(productName);
		Assert.assertEquals(productInfopage.productImaagesCount(), imagesCount);
		}
//  Brand: Apple
//  Product Code: Product 18
//  Reward Points: 800
//  Availability: Out Of Stock
	@Test
	public void productInfoTest() {
		searchResult=accountPage.doSearch("macbook");
		productInfopage= searchResult.selectProduct("MacBook Pro");
		
		Map<String, String> actualproductMap= productInfopage.getProductDetailsMap(); 
		
		softassert.assertEquals(actualproductMap.get("Product Code"),"Product 18" );
		softassert.assertEquals(actualproductMap.get("Reward Points"),"800" );
		softassert.assertEquals(actualproductMap.get("Brand"),"Apple" );
		softassert.assertEquals(actualproductMap.get("Availability"),"Out Of Stock" );
		softassert.assertEquals(actualproductMap.get("productPrice"),"$2,000.00" );
		softassert.assertEquals(actualproductMap.get("extraPrice"),"$2,000.00" );
		
		softassert.assertAll();
		
		
	}

}
