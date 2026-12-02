Feature: OpenCart Accounts Page
  As a logged-in user of the OpenCart demo store
  I want to view my account page and search for products
  So that I can manage my account and find what I need

  Background:
    Given user is logged in to the opencart store

  Scenario: Verify accounts page title
    Then accounts page title should be "My Account"

  Scenario: Verify logout link exists
    Then logout link should be displayed on the accounts page

  Scenario: Verify accounts page headers count
    Then accounts page should have 4 headers

  Scenario: Verify accounts page headers list
    Then accounts page headers should match the expected list

  Scenario Outline: Search products and verify results count
    When user searches for "<searchKey>"
    Then the search results count should be <expectedCount>

    Examples:
      | searchKey | expectedCount |
      | macbook   | 3             |
      | imac      | 1             |
      | samsung   | 2             |
