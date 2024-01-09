package com.test.stepDefinitions;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;

import com.test.utils.Message;
import com.test.utils.automations.TestInitialization;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GreenCart_OfferPage {

	TestInitialization test;

	public GreenCart_OfferPage(TestInitialization test) {
		this.test = test;
	}

	@When("the user navigates to the offer page")
	public void the_user_navigates_to_the_offer_page() {
		test.homePage.navigateToOfferPage();
		test.offerPage.switchToWindow();
		Assert.assertTrue(test.offerPage.verifyUserSwitchToOfferPage());
		Message.pass("verify User is on Offer Page");
	}

	@When("searches for the same product with the short name {string} in the offer page")
	public void searches_for_the_same_product_with_the_short_name_in_the_offer_page(String search) {
		test.offerPage.searchTheProductInOfferPage(search);
	}

	@Then("the search results for the product on the offer page appear")
	public void the_search_results_for_the_product_on_the_offer_page_appear() {
		Assert.assertTrue(test.offerPage.verifyProductSearchedIsDisplayed());
		Message.pass("Search Result Appears in Offer Page");
	}

	@Then("the search results on the offer page display the product with the expected name {string}")
	public void the_search_results_on_the_offer_page_display_the_product_with_the_expected_name(String name) {
		test.dealsProductName = test.offerPage.getSearchedProductName();
		assertEquals(test.dealsProductName, name);
		Message.pass("Search Result display with Expected Name");
	}

	@Then("the search results on both pages are expected to be the same")
	public void the_search_results_on_both_pages_are_expected_to_be_the_same() {
		assertEquals(test.homeProductName, test.dealsProductName);
		Message.pass("Search Result Matches for both Home Page and Offer Page");
	}

}
