Feature: CORZAAR IMS Mobile Application

  Scenario Outline: Without OTP
    Given Corzaar IMS  application is Launched
    When User taps the SignIn button
    And User Switches to Institute Portal
    And User enters the Institute Name "<names>"
    And User enters mobile number "<mobile>"
    And User clicks Continue with OTP button
    Then User should gets to expect "<expect>" page

    Examples:
      | names    | mobile | expect       |
      # |          |            | empty        |
      # | merchant |            | emptymobile  |
      # |          | 9080479636 | emptyname    |
      # | a        | 9080479636 | namelength   |
      | merchant | 90804  | numberlength |

  Scenario Outline: Verify Continue with OTP with different Inputs
    Given Corzaar IMS  application is Launched
    When User taps the SignIn button
    And User Switches to Institute Portal
    And User enters the Institute Name "<name>"
    And User enters mobile number "<mobilenumber>"
    And User clicks Continue with OTP button
    Then User should navigates to the OTP page
    When User enters the OTP number "<otp>"
    And User clicks the Verify and Continue button
    Then User should gets to expected "<expected>" page

    Examples:
      | name     | mobilenumber | otp    | expectedpage |
      | merchant | 9080479636   |        | emptyotp     |
      | merchant | 9080479636   | 482    | otplength    |
      | merchant | 9080479636   | ++++++ | specialotp   |
      | merchant | 9080479636   | 482913 | Validotp     |
