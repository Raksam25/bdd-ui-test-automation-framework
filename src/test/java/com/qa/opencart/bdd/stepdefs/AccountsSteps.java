package com.qa.opencart.bdd.stepdefs;

import java.util.List;

import org.testng.Assert;

import com.qa.opencart.bdd.context.TestContext;
import com.qa.opencart.constants.AppConstants;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AccountsSteps {

	private final TestContext testContext;

	public AccountsSteps(TestContext testContext) {
		this.testContext = testContext;
	}

	@Then("accounts page title should be {string}")
	public void accounts_page_title_should_be(String expectedTitle) {
		Assert.assertEquals(testContext.getAccPage().getAccountsPageTitle(), expectedTitle);
	}

	@Then("logout link should be displayed on the accounts page")
	public void logout_link_should_be_displayed_on_the_accounts_page() {
		Assert.assertTrue(testContext.getAccPage().isLogoutLinkExist());
	}

	@Then("accounts page should have {int} headers")
	public void accounts_page_should_have_headers(int expectedCount) {
		Assert.assertEquals(testContext.getAccPage().getTotalAccountsPageHeader(), expectedCount);
	}

	@Then("accounts page headers should match the expected list")
	public void accounts_page_headers_should_match_the_expected_list() {
		List<String> actualHeaders = testContext.getAccPage().getAccPageHeaders();
		Assert.assertEquals(actualHeaders, AppConstants.EXPECTED_ACC_PAGE_HEADERS_LIST);
	}

	@When("user searches for {string}")
	public void user_searches_for(String searchKey) {
		testContext.setResultsPage(testContext.getAccPage().doSearch(searchKey));
	}

	@Then("the search results count should be {int}")
	public void the_search_results_count_should_be(int expectedCount) {
		Assert.assertEquals(testContext.getResultsPage().getSearchResultsCount(), expectedCount);
	}

}
