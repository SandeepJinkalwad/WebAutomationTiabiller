@smoke

Feature: Login
 Background:
  Given user is logged into the application
  Scenario: Valid login
 
    When user enters valid username and password
    Then user should be logged in successfully
    And user should verify the title