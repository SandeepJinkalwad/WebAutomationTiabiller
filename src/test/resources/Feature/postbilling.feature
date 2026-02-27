@postbilling

Feature: PostBilling Search
 Background:
 Given user is on login page
  Scenario: User searches postbilling records
   
    When user navigates to postbilling
    And user selects postbilling practice name
    And user selects postbilling service location
    And user Clear Date Field
    And user clicks postbilling search