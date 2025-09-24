Feature: Product Details Visibility on Automation Exercise

    @TestProducts
  Scenario: Verify product details are visible after navigating to a product
    Given user is on login page
    When user enters valid credentials
    Then user should be redirected to the home page
    When I click on the Products button
    Then I should land on the "ALL PRODUCTS" page
    And The product list should be visible
    When I click on "View Product" for the first product
    Then I should be navigated to the product detail page
    And I should see product details including name, category, price, availability, condition, and brand
