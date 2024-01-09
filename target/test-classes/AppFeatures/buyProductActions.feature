Feature: Search Product in Home and Offer Page

	@CheckoutTest
  Scenario Outline: Add to cart a product and proceed to checkout Page
    Given the user is on the GreenKart home page
    When the user searches for a product with the short name "<ShortName>" in the home page
    Then the search results for the product on the home page appear
    
    When the user clicks the increment button <number> times
    And the user clicks the Add To Cart button
    Then an Added message appears in place of the Add To Cart button
    
    When the user clicks the Cart Info button
    Then the added product appears with the correct amount of product and price in the Cart Info block
    
    When the user clicks the Proceed To Checkout button
    Then the user is redirected to the Checkout page
    And the added product appears with the correct amount of product and price in the Checkout Page
    
  Examples: 
    | ShortName | number |
    | Tom       | 4      |
    | Beet			|	6 		 |
    | Beans			| 1		   |
    | Walnuts		| 0	     |
    
 
 
 