package com.test.utils.automations;

import org.openqa.selenium.WebDriver;

import com.test.pageObjects.CheckOutPage;
import com.test.pageObjects.HomePage;
import com.test.pageObjects.OfferPage;

public class TestInitialization {

	public WebDriver driver;
	DriverManager initDriver;
	public HomePage homePage;
	public OfferPage offerPage;
	public CheckOutPage checkoutPage;
	public String homeProductName, dealsProductName;
	public int productPrice, totalPrice, quantity;

	public TestInitialization() {
		DriverManager initDriver = new DriverManager();
		driver = initDriver.setDriver();
		homePage = new HomePage(driver);
		offerPage = new OfferPage(driver);
		checkoutPage = new CheckOutPage(driver);
	}
}
