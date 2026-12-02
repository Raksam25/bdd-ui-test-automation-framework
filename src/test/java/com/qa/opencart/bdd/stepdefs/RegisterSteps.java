package com.qa.opencart.bdd.stepdefs;

import org.testng.Assert;

import com.qa.opencart.bdd.context.TestContext;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterSteps {

	private final TestContext testContext;

	public RegisterSteps(TestContext testContext) {
		this.testContext = testContext;
	}

	@Given("user navigates to the register page")
	public void user_navigates_to_the_register_page() {
		testContext.setRegisterPage(testContext.getLoginPage().navigateToRegisterPage());
	}

	@When("user registers with firstname {string}, lastname {string}, telephone {string}, password {string} and subscribe {string}")
	public void user_registers_with_details(String firstname, String lastname, String telephone, String password,
			String subscribe) {
		String email = "uiautomation" + System.currentTimeMillis() + "@open.com";
		boolean registered = testContext.getRegisterPage().userRegisteration(firstname, lastname, email, telephone,
				password, subscribe);
		testContext.setRegistrationSucceeded(registered);
	}

	@Then("the registration should succeed")
	public void the_registration_should_succeed() {
		Assert.assertTrue(testContext.isRegistrationSucceeded());
	}

}
