@sanity


Feature: End to End Sanity Test

  Scenario: Create a claim successfully
    When user navigates to create claim
    And user fills claim basic details
    And user adds insurance details
    And user adds charge capture details
    And user submits the claim
    Then claim should be created successfully

  Scenario: User searches prebilling records
    When user navigates to prebilling
    And user selects Prebilling practice name
    And user selects service location
    And user Clear prebilling DOS Field
    And user clicks search

  Scenario: User searches and views collection details
    When user navigates to Collection page
    And user selects collection practice name
    And user enters patient name
    And user selects payor type
    And user selects payment type
    And user click payment from
    And user selects payment method
    And user clicks search button
    And user clicks All button
    Then user clicks View button

  Scenario: User validates ERA balances and payment details
    When user navigates to ERA
    And user selects ERA practice name
    And user selects received since
    And user selects status
    And user clicks search in ERA
    Then user views ERA
