Feature: OpenCart Product Info Page
  As a logged-in user of the OpenCart demo store
  I want to view product details after searching
  So that I can verify the product information shown is correct

  Background:
    Given user is logged in to the opencart store

  Scenario: Verify product header after selecting a search result
    When user searches for "macbook"
    And user selects product "MacBook Pro" from the search results
    Then the product header should be "MacBook Pro"

  Scenario: Verify product details
    When user searches for "macbook"
    And user selects product "MacBook Pro" from the search results
    Then the product details should be:
      | Brand          | Apple      |
      | Product Code   | Product 18 |
      | Reward Points  | 800        |
      | Availability   | In Stock   |
      | productprice   | $2,000.00  |
      | extaxprice     | $2,000.00  |

  Scenario Outline: Verify product images count
    When user searches for "<searchKey>"
    And user selects product "<productName>" from the search results
    Then the product images count should be <imagesCount>

    Examples:
      | searchKey | productName              | imagesCount |
      | macbook   | MacBook Pro              | 4           |
      | imac      | iMac                     | 3           |
      | samsung   | Samsung SyncMaster 941BW | 1           |
      | samsung   | Samsung Galaxy Tab 10.1  | 7           |
      | canon     | Canon EOS 5D             | 3           |
