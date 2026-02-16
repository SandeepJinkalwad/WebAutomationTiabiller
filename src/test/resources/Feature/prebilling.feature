@prebilling
 
Feature: PreBilling Search
  Background:
  Given user is logged into the application
  Scenario: User searches prebilling records
  

    When user navigates to prebilling
    And user selects Prebilling practice name
    And user selects service location
    And user Clear prebilling DOS Field
    And user clicks search