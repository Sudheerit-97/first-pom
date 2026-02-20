package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.util.ElementUtil;

public class searchResultsPage {
	
	 private WebDriver driver; 
	    private ElementUtil eleutil; 
	    
	
		private By searchProduct= By.cssSelector("div.product-thumb"); 
		
		public searchResultsPage(WebDriver driver) {
			  this.driver= driver; 
			  eleutil = new ElementUtil(driver); 
		  }
		
//		public String getAccountPagetitle () {
//			String acountTitle= eleutil.waitForTitleIs(AppConstants.ACCOUNT_PAGE_TITLE, 5);
//			System.out.println("page tittle :"+acountTitle);
//			return acountTitle; 
//		}
//	    public int getSearchProductCount() {
//	    	System.out.println("product count is 3");
//	    	return eleutil.waitForElementsPresence(searchProduct, 5).size();
//	    	
//	    }
	    public int getSearchProductCount() {
	        // Wait for products to appear
	        int count = eleutil.waitForElementsPresence(searchProduct, 5).size();
	        System.out.println("Actual product count is: " + count);
	        return count;
	    }

	    public ProductInfoPage selectProduct(String productName) {
	    	System.out.println("Searching for product:"+productName);
	    	eleutil.waitForElementVisible(By.linkText(productName), 10).click();
	    	return new ProductInfoPage(driver); 
	    }

}
