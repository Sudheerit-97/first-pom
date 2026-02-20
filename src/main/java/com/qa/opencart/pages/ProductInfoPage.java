package com.qa.opencart.pages;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.opencart.util.ElementUtil;

public class ProductInfoPage {

	private WebDriver driver;
	private ElementUtil eleutil;
	private Map<String, String> productMap = new LinkedHashMap<String, String>();

	private By productHeader = By.tagName("h1");
	private By Images = By.cssSelector("ul.thumbnails img");
	private By productMetaData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[1]/li");
	private By productPriceData = By.xpath("(//div[@id='content']//ul[@class='list-unstyled'])[2]/li");

	public ProductInfoPage(WebDriver driver) {
		this.driver = driver;
		eleutil = new ElementUtil(driver);
	}

	public String getProductHeader() {
		String header = eleutil.doGetElementText(productHeader);
		System.out.println(header);
		return header;
	}

	public int productImaagesCount() {
		int totalImages = eleutil.waitForElementsVisible(Images, 10).size();
		System.out.println("Image count for Product" + getProductHeader() + ":: " + totalImages);
		return totalImages;
	}

//  Brand: Apple
//  Product Code: Product 18
//  Reward Points: 800
//  Availability: Out Of Stock
	public void getProductMetadata() {
		List<WebElement> metaList = eleutil.getElements(productMetaData);
		for (WebElement e : metaList) {
			String Text = e.getText();
			String metaKey = Text.split(":")[0].trim();
			String metaValue = Text.split(":")[1].trim();
			productMap.put(metaKey, metaValue);
		}

	}
//	$2,000.00
//	Ex Tax: $2,000.00
	public void getProductPriceData() {
		List<WebElement> priceList = eleutil.getElements(productPriceData);
		String price= priceList.get(0).getText();
		String exTaxPrice= priceList.get(1).getText().split(":")[1].trim();
		productMap.put("productPrice", price);
		productMap.put("extraPrice", exTaxPrice);
		
		}
	public Map<String, String> getProductDetailsMap() {
		productMap.put("heder", getProductHeader()); 
		productMap.put("imageCount", String.valueOf(productImaagesCount()));
		getProductMetadata();
		getProductPriceData(); 
		System.out.println("metadata od the product:/N" + productMap);
		return productMap;
	}
}
