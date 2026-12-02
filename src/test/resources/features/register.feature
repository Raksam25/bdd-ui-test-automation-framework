Feature: OpenCart User Registration
  As a visitor of the OpenCart demo store
  I want to register a new account
  So that I can shop as a registered user

  Background:
    Given user is on the opencart login page
    And user navigates to the register page

  Scenario Outline: Register a new user
    When user registers with firstname "<firstname>", lastname "<lastname>", telephone "<telephone>", password "<password>" and subscribe "<subscribe>"
    Then the registration should succeed

    Examples:
      | firstname | lastname  | telephone  | password    | subscribe |
      | veena     | automation| 9898989898 | veena@123   | yes       |
      | ravi      | api       | 8989898989 | ravi@123    | no        |
      | vibha     | selenium  | 8789878789 | vibha@123   | yes       |
