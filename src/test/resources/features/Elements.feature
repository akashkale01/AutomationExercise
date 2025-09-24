



  Feature: Submit Text Box Form - small dataset
#
  #Scenario Outline: Submit text box form
    #Given User enters full name "<FullName>"
    #And User enters email "<Email>"
    #And User enters current address "<CurrentAddress>"
    #And User enters permanent address "<PermanentAddress>"
    #When User clicks submit
    #Then User should see details correctly displayed
#
  #Examples:
    #| FullName    | Email           | CurrentAddress | PermanentAddress |
    #| Akash Kale  | akash@test.com  | Pune, India    | Mumbai, India   |
    #| John Doe    | john@test.com   | Delhi, India   | Bangalore, India|


@Test1
  Scenario: Fill and submit text box form
    Given User enters full name "Akash Kale"
    And User enters email "akash@test.com"
    And User enters current address "Pune, India"
    And User enters permanent address "Mumbai, India"
    When User clicks on submit button
    Then User should see details correctly displayed
    
    
