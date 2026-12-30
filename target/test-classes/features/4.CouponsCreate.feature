Feature: Corzaar IMS Mobile Automation

  Background:
    Given User Launch the mobile application and Login
    Then Validate user is on the merchant portal

  Scenario Outline: Institute creates a coupon and submits for admin review
    Given User taps Coupons module
    When User taps New coupon button
    And User enters the "<couponCode>" for the coupon
    And user enters "<description>" of the coupon
    And User taps the "<percent>" discount percent for coupon
    And User Set the "<restrict>" coupons apply only to
    Then User taps submit for admin review button for coupon approval

    Examples:
      | couponCode    | description         | percent | restrict    |
      | NEWMOBLEARN20 | useful for students | 20      | All courses |
