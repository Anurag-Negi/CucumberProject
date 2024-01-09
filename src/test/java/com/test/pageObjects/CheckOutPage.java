package com.test.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.test.utils.Message;

public class CheckOutPage extends BasePageObjects {

	By text_productName = By.cssSelector("p[class='product-name']");
	By text_quantity = By.cssSelector("p[class='quantity']");
	By text_amount = By.cssSelector("p[class='amount']");
	By btn_applyPromo = By.cssSelector("button[class='promoBtn']");
	By btn_placeOrder = By.xpath("//button[contains(text(),'Place Order')]");

	public CheckOutPage(WebDriver driver) {
		super(driver);
	}

	public String getProductName() {
		Message.log("Get Product Name for verification");
		return driver.findElement(text_productName).getText().split("-")[0].trim();
	}

	public String getQuanityAmount() {
		Message.log("Get Quantity Amount for verification");
		return driver.findElement(text_quantity).getText().trim();
	}

	public String getPriceAmount() {
		Message.log("Get Quantity Amount for verification");
		return driver.findElements(text_amount).get(0).getText().trim();
	}

	public String getTotalAmount() {
		Message.log("Get Quantity Amount for verification");
		return driver.findElements(text_amount).get(1).getText().trim();
	}

	public Boolean verifyApplyPromoButtonVisible() {
		return driver.findElement(btn_applyPromo).isDisplayed();
	}

	public Boolean verifyPlaceOrderButtonVisible() {
		return driver.findElement(btn_placeOrder).isDisplayed();
	}
}
