@createClaim

Feature: Create Claim
 Background:
  Given user is logged into the application
  Scenario: Create a claim successfully
 
  
    When user navigates to create claim
    And user fills claim basic details
    And user adds insurance details
    And user adds charge capture details
    And user submits the claim
    Then claim should be created successfully