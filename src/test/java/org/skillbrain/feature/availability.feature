Feature: Create event, set ticket purchase window, and publish


  Scenario: Create event with ticket availability
    Given User logged in
    When Click on Create event
    Then I fill in event details
    Then I click on Next
    And I click on Create ticket
    Then I enter ticket name and ticket price
    And I click on Ticket configuration
    And I click on Availability schedule
    Then I set ticket purchase availability
    Then I click on Save
    And I click on Next after Save
    Then I click on Next again
    And I click on Publish event