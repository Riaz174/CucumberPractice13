Feature: Contact us Function
  Going to verify the contact us page of the application.

  Background: 
    Given User navigate to the protraining.com
    When User clicks the contact link
    Then User sees join us form displays
@Adhoc
  Scenario Outline: 
    Verify if user clicks the submit button without entering required fields it shows validation error.

    When User clicks the register button
    Then User is able to see the validation error
    When User enter the name "<Name>"
    Then User will see "<Ids>"

    Examples: 
      | Name    | Ids |
      | Rizwan  |  90 |
      | Shahbaz |  80 |
      | Asim    |  60 |
@Function
  Scenario Outline: 
    Verify if user clicks the submit button without entering required fields it shows validation error.

    When User clicks the register button
    Then User is able to see the validation error
    When User enter the name "<Name>"
    Then User will see "<Ids>"

    Examples: 
      | Name    | Ids |
      | Rizwan  |  90 |
      | Shahbaz |  80 |
      | Asim    |  60 |
