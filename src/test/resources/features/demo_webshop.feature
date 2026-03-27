Feature: Purchase product in Demo Web Shop

  As a user
  I want to register and purchase a product
  So that I can validate the purchase flow successfully

  Scenario: Successful purchase of a product

    Given that the user is on the Demo Web Shop page
    When the user registers with valid data
    And logs into the application
    And selects a product category
    And adds a product to the shopping cart
    And proceeds to checkout
    And enters shipping information
    And selects credit card as payment method
    And confirms the order
    Then the user should see the confirmation message "Your order has been successfully processed!"