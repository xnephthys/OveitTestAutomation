Feature: Organizer cancels a pending registration


  Scenario: Cancel a pending order from event page
    Given Login on Oveit
    When I open More menu
    And I open Orders from More menu
    And I open order with id "99628"
    And I click Deny on the order
    Then The order is denied successfully