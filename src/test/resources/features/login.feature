Feature: OpenCart Login Page
  As a user of the OpenCart demo store
  I want to verify the login page elements and be able to log in
  So that I can access my account

  Background:
    Given user is on the opencart login page

  Scenario: Verify login page title
    Then login page title should be "Account Login"

  Scenario: Verify login page URL
    Then login page URL should contain "route=account/login"

  Scenario: Verify forgot password link exists
    Then forgot password link should be displayed

  Scenario: Verify logo exists on login page
    Then login page logo should be displayed

  Scenario: Login with valid credentials
    When user logs in with valid credentials
    Then user should land on the accounts page with title "My Account"

  Scenario Outline: Login with invalid credentials is rejected
    When user attempts login with username "<username>" and password "<password>"
    Then the login attempt should be rejected with an invalid credentials error

    Examples:
      | username        | password  |
      | name@gmail.com  | test@123  |
      | name@@gmail.com | test@123  |
      | name            | test@123  |
      | name@gmail      | test123   |
      |                 | test@123  |
