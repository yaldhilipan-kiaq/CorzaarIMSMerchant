@course
Feature: Corzaar IMS Mobile Application

  Scenario Outline: Verify Course Creation in Courses module
    Given User tap Create a course button
    When User taps Add Course button
    And User enters the "<title>" of the course
    And user enters "<description>" of the course
    And User taps the "<category>" for the course
    And User Set the "<duration>" for the Course
    And User sets the Course "<fee>"
    Then User taps submit for admin review button

    Examples:
      | title          | description           | category   | duration | fee |
      | Mobile Testing | Useful for mobile apk | Technology | 3 months | 0   |
