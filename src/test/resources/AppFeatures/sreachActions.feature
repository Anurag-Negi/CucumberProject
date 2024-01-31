Feature: Search and Place Order for the Product
 
 @SearchTest
 Scenario Outline: Search of same prodcut in both home and offer page
    Given the user is on the GreenKart home page
    When the user searches for a product with the short name "<ShortName>" in the home page
    Then the search results for the product on the home page appear
    And the search results on the home page display the product with the expected name "<FullName>"
    
    When the user navigates to the offer page
    And searches for the same product with the short name "<ShortName>" in the offer page
    Then the search results for the product on the offer page appear
    And the search results on the offer page display the product with the expected name "<FullName>"
    
    And the search results on both pages are expected to be the same
    
    Examples: 
    | ShortName | FullName |
    | Tom       | Tomato   |
    | Beet			| Beetroot |
    | Beans			| Beans		 |
 