package com.qa.opencart.bdd.stepdefs;

import java.util.Map;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.qa.opencart.bdd.context.TestContext;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductSteps {

	private final TestContext testContext;

	public ProductSteps(TestContext testContext) {
		this.testContext = testContext;
	}

	@When("user selects product {string} from the search results")
	public void user_selects_product_from_the_search_results(String productName) {
		testContext.setProductInfoPage(testContext.getResultsPage().selectProduct(productName));
	}

	@Then("the product header should be {string}")
	public void the_product_header_should_be(String expectedHeader) {
		Assert.assertEquals(testContext.getProductInfoPage().getProductHeader(), expectedHeader);
	}

	@Then("the product details should be:")
	public void the_product_details_should_be(io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> expectedData = dataTable.asMap(String.class, String.class);
		Map<String, String> actualData = testContext.getProductInfoPage().getProductData();

		SoftAssert softAssert = new SoftAssert();
		for (Map.Entry<String, String> expected : expectedData.entrySet()) {
			softAssert.assertEquals(actualData.get(expected.getKey()), expected.getValue(),
					"mismatch for key: " + expected.getKey());
		}
		softAssert.assertAll();
	}

	@Then("the product images count should be {int}")
	public void the_product_images_count_should_be(int expectedCount) {
		Assert.assertEquals(testContext.getProductInfoPage().getProductImagesCount(), expectedCount);
	}

}
