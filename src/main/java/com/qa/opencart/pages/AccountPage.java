package com.qa.opencart.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.util.ElementUtil;

public class AccountPage {
	 private WebDriver driver; 
	    private ElementUtil eleutil; 
	    
		private By LogoutLink= By.linkText("Logout"); 
		private By myAccountLink = By.linkText("My Account"); 
		private By headers = By.xpath("//h2"); 
		private By search= By.name("search");
		private By searchIcon= By.cssSelector("div#search button"); 
		
		public AccountPage(WebDriver driver) {
			  this.driver= driver; 
			  eleutil = new ElementUtil(driver); 
		  }
		
		public String getAccountPagetitle () {
			
			
			String acountTitle= eleutil.waitForTitleIs(AppConstants.ACCOUNT_PAGE_TITLE, 5);
			System.out.println("page tittle :"+acountTitle);
			return acountTitle; 
		}
		public String getCurrentAccountPageURL() {
		    return eleutil.waitForURLContains(AppConstants.ACCOUNT_PAGE_URL_FRACTION, 5);
		}
		
		public boolean isLogoutLinkExist() {
			return eleutil.waitForElementVisible(LogoutLink, 10).isDisplayed();
		}
		public boolean isMyaccountLinkExist() {
			return eleutil.waitForElementVisible(myAccountLink, 5).isDisplayed();
		}
		public List<String> headersList() {
			List<WebElement> hederseleText= eleutil.getElements(headers);
			List<String> headerList= new ArrayList<String> ();
			for (WebElement e :hederseleText ) {
				String header= e.getText(); 
				headerList.add(header);
			}
			return headerList;
		}
       
		public searchResultsPage doSearch(String SearchKey) {
			System.out.println("Searching for:"+ SearchKey);
			eleutil.doSendKeys(search, SearchKey);
			eleutil.doClick(searchIcon);
			return new searchResultsPage(driver);
		}
}
