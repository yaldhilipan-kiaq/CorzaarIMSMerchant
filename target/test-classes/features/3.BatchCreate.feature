Feature: Corzaar IMS Mobile Automation

  Background:
    Given User Launch the mobile application and Login
    Then Validate user is on the merchant portal

  Scenario Outline: Institute creates a Batches and submits for admin review
    Given User taps Batches module
    When User taps New Batch button
    And User Select Course  "<course>" for the batch
    And user sets  the  "<schedule>" of the batch
    And User enters the "<coordinator>" for the batch
    And User enters the "<start>" date of the batch
    And User enters the "<end>" enddate of the batch
    And User sets the "<seats>" limit for the batch
    And User enters the "<link>" live class link
    Then User taps submit for admin review button for  approval

    Examples:
      | course         | schedule                           | coordinator | start      | end        | seats | link |
      | Mobile Testing | Monday,Wednesday-7:00PM to 9:00 PM | Trainer     | 2027-01-01 | 2027-03-31 | 30    |      |
