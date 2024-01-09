package com.test.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.test.utils.Message;

public class HomePage extends BasePageObjects {
	private By text_logoLoc = By.cssSelector("div[class='brand greenLogo']");
	private By input_searchLoc = By.cssSelector("input[class='search-keyword']");
	private By text_productNameLoc = By.cssSelector("h4[class='product-name']");
	private By link_Deals = By.linkText("Top Deals");
	private By btn_increment = By.cssSelector("a[class='increment']");
	private By btn_decrement = By.cssSelector("a[class='decrement']");
	private By btn_addToCart = By.cssSelector("div[class='product-action'] button");
	private By btn_cartInfo = By.cssSelector("a[class='cart-icon'] img");
	private By btn_checkout = By.cssSelector("div[class*='cart-preview'] div[class='action-block'] button");
	private By text_productPrice = By.cssSelector("p[class='product-price']");

	private By text_cartInfoName = By.cssSelector("div[class='cart-preview active'] p[class='product-name']");
	private By text_cartInfoPrice = By.cssSelector("div[class='cart-preview active'] p[class='product-price']");
	private By text_cartInfoQuantity = By.cssSelector("div[class='cart-preview active'] p[class='quantity']");
	private By text_cartInfoAmount = By.cssSelector("div[class='cart-preview active'] p[class='amount']");

	public HomePage(WebDriver driver) {
		super(driver);
	}

	public String getLogoNameOnGreenKartPage() {
		String logoName = driver.findElement(text_logoLoc).getText().trim();
		Message.log("Get Logo Name on Green Kart Page");
		return logoName;
	}

	public void searchProduct(String search) {
		driver.findElement(input_searchLoc).sendKeys(search);
		hardWait(2);
		Message.action("User Searched the product with Name " + search);
	}

	public boolean verifySearchedProductDisplayed() {
		return driver.findElement(text_productNameLoc).isDisplayed();

	}

	public String getSearchedProductName() {
		By text_productNameLoc = By.cssSelector("h4[class='product-name']");
		String homeProductName = driver.findElement(text_productNameLoc).getText().split("-")[0].trim();
		Message.action("Get Searched Product name " + homeProductName);
		return homeProductName;
	}

	public void navigateToOfferPage() {
		driver.findElement(link_Deals).click();
		Message.action("Offer Page Link Clikced");
		hardWait(2);
	}

	public void clickOnIncrementButton(int times) {
		Message.log("Clicking on Increment Button for " + times + " times");
		for (int i = 0; i < times; i++) {
			driver.findElement(btn_increment).click();
		}
		Message.action("Clicked on Increment Button for " + times + " times");
	}

	public void clickOnDecrementButton(int times) {
		Message.log("Clicking on Decrement Button for " + times + " times");
		for (int i = 0; i < times; i++) {
			driver.findElement(btn_decrement).click();
		}
		Message.action("Clicked on Decrement Button for " + times + " times");
	}

	public void clickOnAddToCartButton() {
		Message.log("Clicking on Add To Cart Button");
		driver.findElement(btn_addToCart).click();
		Message.action("Clicked on Add To Cart Button");
	}

	public void clickOnProceedToCheckoutButton() {
		Message.log("Clicking on PROCEED TO CHECKOUT Button");
		driver.findElement(btn_checkout).click();
		Message.action("Clicked on PROCEED TO CHECKOUT Button");
	}

	public String getAddedMessageAppear() {
		Message.log("Verifying Added Message Appear on Add To Cart Button");
		return driver.findElement(btn_addToCart).getText().split(" ")[1].trim();
	}

	public void clickOnCartInfoButton() {
		Message.log("Clicking on Cart Info Button");
		driver.findElement(btn_cartInfo).click();
		Message.action("Clicked on Cart Info Button");
	}

	public int getSearchedProductPrice() {
		Message.log("Get the searched Product Price");
		return Integer.parseInt(driver.findElement(text_productPrice).getText().trim());
	}

	public String getCartInfoProductName() {
		Message.log("Get the Product Name from Cart Info");
		return driver.findElement(text_cartInfoName).getText().split("-")[0].trim();
	}

	public String getCartInfoProductPrice() {
		Message.log("Get the Product price from Cart Info");
		return driver.findElement(text_cartInfoPrice).getText().trim();
	}

	public String getCartInfoProductAmount() {
		Message.log("Get the Product Amount from Cart Info");
		return driver.findElement(text_cartInfoAmount).getText().trim();
	}

	public String getCartInfoProductQuantity() {
		Message.log("Get the Product Quantity from Cart Info");
		return driver.findElement(text_cartInfoQuantity).getText().split(" ")[0].trim();
	}

}
