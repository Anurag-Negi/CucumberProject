package com.test.stepDefinitions;

import static com.test.utils.YamlReader.getYamlValue;

import org.testng.Assert;

import com.test.utils.Message;
import com.test.utils.automations.TestInitialization;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GreenCart_HomePage {

	TestInitialization test;
	String url;

	public GreenCart_HomePage(TestInitialization test) {
		this.test = test;
		url = getYamlValue("app_Url");
	}

	@Given("the user is on the GreenKart home page")
	public void the_user_is_on_the_green_kart_home_page() {
		test.homePage.launchURL(url);
		String logoName = test.homePage.getLogoNameOnGreenKartPage();
		Assert.assertEquals(logoName, "GREENKART");
		Message.log("User in on Green Kart Home Page");
	}

	@When("the user searches for a product with the short name {string} in the home page")
	public void the_user_searches_for_a_product_with_the_short_name_in_the_home_page(String search) {
		test.homePage.searchProduct(search);
	}

	@Then("the search results for the product on the home page appear")
	public void the_search_results_for_the_product_on_the_home_page_appear() {
		Assert.assertTrue(test.homePage.verifySearchedProductDisplayed());
	}

	@Then("the search results on the home page display the product with the expected name {string}")
	public void the_search_results_on_the_home_page_display_the_product_with_the_expected_name(String name) {
		test.homeProductName = test.homePage.getSearchedProductName();
		Assert.assertEquals(test.homeProductName, name);
	}

	@When("the user clicks the increment button {int} times")
	public void the_user_clicks_the_increment_button_times(Integer times) {
		test.homePage.clickOnIncrementButton(times);
		test.productPrice = test.homePage.getSearchedProductPrice();
		test.quantity = times + 1;
		test.totalPrice = test.productPrice * test.quantity;
		test.homeProductName = test.homePage.getSearchedProductName();
	}

	@When("the user clicks the Add To Cart button")
	public void the_user_clicks_the_add_to_cart_button() {
		test.homePage.clickOnAddToCartButton();
	}

	@Then("an Added message appears in place of the Add To Cart button")
	public void an_added_message_appears_in_place_of_the_add_to_cart_button() {
		Assert.assertEquals(test.homePage.getAddedMessageAppear(), "ADDED");
		Message.pass("Added Meesage Appear");
	}

	@When("the user clicks the Cart Info button")
	public void the_user_clicks_the_cart_info_button() {
		test.homePage.clickOnCartInfoButton();
	}

	@Then("the added product appears with the correct amount of product and price in the Cart Info block")
	public void the_added_product_appears_with_the_correct_amount_of_product_and_price_in_the_cart_info_block() {
		Assert.assertEquals(test.homeProductName, test.homePage.getCartInfoProductName());
		Assert.assertEquals(String.valueOf(test.productPrice), test.homePage.getCartInfoProductPrice());
		Assert.assertEquals(String.valueOf(test.quantity), test.homePage.getCartInfoProductQuantity());
		Assert.assertEquals(String.valueOf(test.totalPrice), test.homePage.getCartInfoProductAmount());
		Message.pass("Added Product with correct price, correct quantity and correct Amount Appears in Cart Info Page");
	}

	@When("the user clicks the Proceed To Checkout button")
	public void the_user_clicks_the_proceed_to_checkout_button() {
		test.homePage.clickOnProceedToCheckoutButton();
	}

}
