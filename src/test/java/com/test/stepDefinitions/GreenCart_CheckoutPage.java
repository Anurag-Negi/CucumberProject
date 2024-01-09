package com.test.stepDefinitions;

import org.testng.Assert;

import com.test.utils.Message;
import com.test.utils.automations.TestInitialization;

import io.cucumber.java.en.Then;

public class GreenCart_CheckoutPage {

	TestInitialization test;

	public GreenCart_CheckoutPage(TestInitialization test) {
		this.test = test;
	}

	@Then("the user is redirected to the Checkout page")
	public void the_user_is_redirected_to_the_checkout_page() {
		Assert.assertTrue(test.checkoutPage.verifyApplyPromoButtonVisible());
		Message.pass("Verified Apply Promo Button Visible");
		Assert.assertTrue(test.checkoutPage.verifyPlaceOrderButtonVisible());
		Message.pass("Verified Place Order Button Visible");
	}

	@Then("the added product appears with the correct amount of product and price in the Checkout Page")
	public void the_added_product_appears_with_the_correct_amount_of_product_and_price_in_the_checkout_page() {
		Assert.assertEquals(test.homeProductName, test.checkoutPage.getProductName());
		Assert.assertEquals(test.productPrice, Integer.parseInt(test.checkoutPage.getPriceAmount()));
		Assert.assertEquals(test.quantity, Integer.parseInt(test.checkoutPage.getQuanityAmount()));
		Assert.assertEquals(test.totalPrice, Integer.parseInt(test.checkoutPage.getTotalAmount()));
		Message.pass("Added Product with correct price, correct quantity and correct Amount Appears in Checkout Page");
	}

}
