Feature: Create Event with Whitelist


  Scenario: User creates an event and enables whitelist
    Given User is logged in
    When I click on Create event
    Then I fill in event name, start date, start time and location
    And I click on Next in whitelist
    And I click on Create ticket in whitelist
    Then I enter ticket name and ticket price for whitelist
    And I click on Ticket configuration in whitelist
    And I click on Approval List
    Then I enable whitelist
    And I click on Save in whitelist
    And I click on Next again in whitelist
    And I click on Next after Next
    And I click on Publish event in whitelist
    Then Event is successfully published