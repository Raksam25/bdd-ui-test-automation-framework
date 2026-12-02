package com.qa.opencart.bdd.hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.qa.opencart.bdd.context.TestContext;
import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.LoginPage;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

	private final TestContext testContext;

	public Hooks(TestContext testContext) {
		this.testContext = testContext;
	}

	@Before
	public void setUp() {
		DriverFactory driverFactory = new DriverFactory();
		testContext.setDriverFactory(driverFactory);
		testContext.setProp(driverFactory.initProp());
		testContext.setDriver(driverFactory.initDriver(testContext.getProp()));
		testContext.setLoginPage(new LoginPage(testContext.getDriver()));
	}

	@After
	public void tearDown(Scenario scenario) {
		if (scenario.isFailed() && testContext.getDriver() != null) {
			byte[] screenshot = ((TakesScreenshot) testContext.getDriver()).getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshot, "image/png", scenario.getName());
		}
		DriverFactory.quitDriver();
	}

}
