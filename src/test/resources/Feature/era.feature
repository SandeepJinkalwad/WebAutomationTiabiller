@era
   
Feature: ERA Search and Validation
 Background:
  Given user is logged into the application
 Scenario: User validates ERA balances and payment details

    When user navigates to ERA
    And user selects ERA practice name
    And user selects received since
    And user selects status
    And user clicks search in ERA
    Then user views ERA
    And ERA balance should match
    And paid amount should match
    And adjustment amount should match
    And patient responsibility should match