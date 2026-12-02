package com.qa.opencart.bdd.stepdefs;

import org.testng.Assert;

import com.qa.opencart.bdd.context.TestContext;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	private final TestContext testContext;

	public LoginSteps(TestContext testContext) {
		this.testContext = testContext;
	}

	@Given("user is on the opencart login page")
	public void user_is_on_the_opencart_login_page() {
		// DriverFactory.initDriver() (invoked in the Before hook) already navigates
		// to the configured url, which is the login page for this suite.
		Assert.assertNotNull(testContext.getLoginPage());
	}

	@Then("login page title should be {string}")
	public void login_page_title_should_be(String expectedTitle) {
		String actualTitle = testContext.getLoginPage().getLoginPageTitle();
		Assert.assertEquals(actualTitle, expectedTitle);
	}

	@Then("login page URL should contain {string}")
	public void login_page_url_should_contain(String expectedUrlFraction) {
		String actualUrl = testContext.getLoginPage().getLoginPageURL();
		Assert.assertTrue(actualUrl.contains(expectedUrlFraction));
	}

	@Then("forgot password link should be displayed")
	public void forgot_password_link_should_be_displayed() {
		Assert.assertTrue(testContext.getLoginPage().isForgotPwdLinkExist());
	}

	@Then("login page logo should be displayed")
	public void login_page_logo_should_be_displayed() {
		Assert.assertTrue(testContext.getLoginPage().isLogoExist());
	}

	@When("user logs in with valid credentials")
	@Given("user is logged in to the opencart store")
	public void user_logs_in_with_valid_credentials() {
		String username = testContext.getProp().getProperty("username");
		String password = testContext.getProp().getProperty("password");
		testContext.setAccPage(testContext.getLoginPage().doLogin(username, password));
	}

	@Then("user should land on the accounts page with title {string}")
	public void user_should_land_on_the_accounts_page_with_title(String expectedTitle) {
		String actualTitle = testContext.getAccPage().getAccountsPageTitle();
		Assert.assertEquals(actualTitle, expectedTitle);
	}

	@When("user attempts login with username {string} and password {string}")
	public void user_attempts_login_with_username_and_password(String username, String password) {
		boolean rejected = testContext.getLoginPage().doInvalidLogin(username, password);
		testContext.setInvalidLoginRejected(rejected);
	}

	@Then("the login attempt should be rejected with an invalid credentials error")
	public void the_login_attempt_should_be_rejected_with_an_invalid_credentials_error() {
		Assert.assertTrue(testContext.isInvalidLoginRejected());
	}

}
