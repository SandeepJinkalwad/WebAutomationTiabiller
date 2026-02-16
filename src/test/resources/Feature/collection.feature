@collection


Feature: Collection Search and View
Background:
  Given user is logged into the application
 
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