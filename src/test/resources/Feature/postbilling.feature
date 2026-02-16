@postbilling

Feature: PostBilling Search
 Background:
  Given user is logged into the application
  Scenario: User searches postbilling records
   
    When user navigates to postbilling
    And user selects postbilling practice name
    And user selects postbilling service location
    And user Clear Date Field
    And user clicks postbilling search