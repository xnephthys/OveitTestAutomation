@gui @login
Feature: Login feature

  @ale
  Scenario: Login with valid credentials
    Given User navigates to login page
    When User logs in with valid credentials
    Then Check user is logged in

