package com.qa.opencart.bdd.context;

import java.util.Properties;

import org.openqa.selenium.WebDriver;

import com.qa.opencart.factory.DriverFactory;
import com.qa.opencart.pages.AccountsPage;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.pages.ProductInfoPage;
import com.qa.opencart.pages.RegisterPage;
import com.qa.opencart.pages.ResultsPage;

/**
 * Shared state injected (via cucumber-picocontainer) into Hooks and all step
 * definition classes for a single scenario run.
 */
public class TestContext {

	private DriverFactory driverFactory;
	private WebDriver driver;
	private Properties prop;

	private LoginPage loginPage;
	private AccountsPage accPage;
	private ResultsPage resultsPage;
	private ProductInfoPage productInfoPage;
	private RegisterPage registerPage;
	private boolean invalidLoginRejected;
	private boolean registrationSucceeded;

	public DriverFactory getDriverFactory() {
		return driverFactory;
	}

	public void setDriverFactory(DriverFactory driverFactory) {
		this.driverFactory = driverFactory;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

	public Properties getProp() {
		return prop;
	}

	public void setProp(Properties prop) {
		this.prop = prop;
	}

	public LoginPage getLoginPage() {
		return loginPage;
	}

	public void setLoginPage(LoginPage loginPage) {
		this.loginPage = loginPage;
	}

	public AccountsPage getAccPage() {
		return accPage;
	}

	public void setAccPage(AccountsPage accPage) {
		this.accPage = accPage;
	}

	public ResultsPage getResultsPage() {
		return resultsPage;
	}

	public void setResultsPage(ResultsPage resultsPage) {
		this.resultsPage = resultsPage;
	}

	public ProductInfoPage getProductInfoPage() {
		return productInfoPage;
	}

	public void setProductInfoPage(ProductInfoPage productInfoPage) {
		this.productInfoPage = productInfoPage;
	}

	public RegisterPage getRegisterPage() {
		return registerPage;
	}

	public void setRegisterPage(RegisterPage registerPage) {
		this.registerPage = registerPage;
	}

	public boolean isInvalidLoginRejected() {
		return invalidLoginRejected;
	}

	public void setInvalidLoginRejected(boolean invalidLoginRejected) {
		this.invalidLoginRejected = invalidLoginRejected;
	}

	public boolean isRegistrationSucceeded() {
		return registrationSucceeded;
	}

	public void setRegistrationSucceeded(boolean registrationSucceeded) {
		this.registrationSucceeded = registrationSucceeded;
	}

}
