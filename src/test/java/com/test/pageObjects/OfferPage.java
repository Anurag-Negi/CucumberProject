package com.test.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.test.utils.Message;

public class OfferPage extends BasePageObjects {

	private By text_colLabel = By.cssSelector("th[aria-label*='Veg/fruit name']");
	private By input_searchLoc = By.cssSelector("input[id='search-field']");
	private By text_searchRow = By.cssSelector("table[class='table table-bordered'] tbody tr td");

	public OfferPage(WebDriver driver) {
		super(driver);
	}

	public Boolean verifyUserSwitchToOfferPage() {
		return driver.findElement(text_colLabel).isDisplayed();
	}

	public void searchTheProductInOfferPage(String search) {
		driver.findElement(input_searchLoc).sendKeys(search);
		hardWait(2);
		Message.action("User Searched the product with Name " + search);
	}

	public Boolean verifyProductSearchedIsDisplayed() {
		return driver.findElements(text_searchRow).get(0).isDisplayed();
	}

	public String getSearchedProductName() {
		return driver.findElements(text_searchRow).get(0).getText().trim();
	}

}
