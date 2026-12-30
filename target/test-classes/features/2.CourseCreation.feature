Feature: Corzaar IMS Mobile Application

  Background:
    Given User Launch the mobile application and Login
    Then Validate user is on the merchant portal

  Scenario Outline: Verify Course Creation in Courses module
    When User tap Create a course button
    And User taps Add Course button
    And User enters the "<title>" of the course
    And user enters "<description>" of the course
    And User tapss the Add module button
    And User enters the Module "<moduletitle>" title
    And User enters the Module "<moduleduration>" duration
    And User enters the Module "<moduledtopics>" topics
    And User enters the Module "<moduledescription>" description
    And User taps the "<category>" for the course
    And User Set the "<duration>" for the Course
    And User sets the Course "<fee>"
    And User taps the Choose image button
    And User Selects a image from the recent files
    Then User taps submit for admin review button

    Examples:
      | title          | description           | moduletitle   | moduleduration | moduledtopics | moduledescription | category   | duration | fee |
      | Mobile Testing | Useful for mobile apk | Mobile Basics | 3 weeks        | Introduction  | Basic Methods     | Technology | 3 months | 0   |
