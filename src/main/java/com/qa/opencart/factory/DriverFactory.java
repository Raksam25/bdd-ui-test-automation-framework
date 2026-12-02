package com.qa.opencart.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.qa.opencart.constants.AppConstants;
import com.qa.opencart.exceptions.BrowserException;
import com.qa.opencart.exceptions.FrameworkException;
import com.qa.opencart.logger.Log;

/**
 * 
 * @author naveenautomationlabs
 *
 */
public class DriverFactory {
	WebDriver driver;
	Properties prop;

	public static volatile String isHighlight;

	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();

	OptionsManager optionsManager;

	/**
	 * This method is used to init the driver on the basis of given browsername.
	 * 
	 * @param browserName
	 * @return it returns driver
	 */
	public WebDriver initDriver(Properties prop) {

		// quit any stale driver left on this thread by a prior call
		quitDriver();

		String browserName = prop.getProperty("browser");
		Log.info(prop.getProperty("testname") + " and browser name is : " + browserName);

		isHighlight = prop.getProperty("highlight");

		optionsManager = new OptionsManager(prop);

		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			if (Boolean.parseBoolean(prop.getProperty("remote"))) {
				// run tcs on remote/container:
				initRemoteDriver("chrome");
			} else {
				// run tcs in local:
				tlDriver.set(new ChromeDriver(optionsManager.getChromeOptions()));
			}
			break;
		case "firefox":
			if (Boolean.parseBoolean(prop.getProperty("remote"))) {
				// run tcs on remote/container:
				initRemoteDriver("firefox");
			} else {
				// run tcs in local:
				tlDriver.set(new FirefoxDriver(optionsManager.getFirefoxOptions()));
			}
			break;
		case "edge":
			if (Boolean.parseBoolean(prop.getProperty("remote"))) {
				// run tcs on remote/container:
				initRemoteDriver("edge");
			} else {
				// run tcs in local:
				tlDriver.set(new EdgeDriver(optionsManager.getEdgeOptions()));
			}
			break;

		case "safari":
			tlDriver.set(new SafariDriver());
			break;

		default:
			Log.error(AppConstants.INVALID_BROWSER_MESSAGE + browserName + " is invalid");
			throw new BrowserException(AppConstants.INVALID_BROWSER_MESSAGE);
		}

		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		getDriver().get(prop.getProperty("url"));

		return getDriver();

	}

	private void initRemoteDriver(String browserName) {
		Log.info("running tests on grid with browser: " + browserName);

		try {

			switch (browserName.toLowerCase().trim()) {
			case "chrome":
				tlDriver.set(
						new RemoteWebDriver(new URL(prop.getProperty("huburl")), optionsManager.getChromeOptions()));
				break;
			case "firefox":
				tlDriver.set(
						new RemoteWebDriver(new URL(prop.getProperty("huburl")), optionsManager.getFirefoxOptions()));
				break;
			case "edge":
				tlDriver.set(new RemoteWebDriver(new URL(prop.getProperty("huburl")), optionsManager.getEdgeOptions()));
				break;

			default:
				Log.error(AppConstants.INVALID_BROWSER_MESSAGE);
				throw new BrowserException(AppConstants.INVALID_BROWSER_MESSAGE);
			}

		} catch (MalformedURLException e) {
			throw new RuntimeException("invalid huburl for remote driver: " + prop.getProperty("huburl"), e);
		}

	}

	/**
	 * quits the driver bound to the current thread (if any) and removes it from the threadlocal
	 */
	public static void quitDriver() {
		if (tlDriver.get() != null) {
			tlDriver.get().quit();
			tlDriver.remove();
		}
	}

	/**
	 * this method is returning the driver with threadlocal
	 * 
	 * @return
	 */
	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	/**
	 * this method is used to init the properties from the config file
	 * 
	 * @return
	 */

	// mvn clean install -Denv="qa"

	public Properties initProp() {
		prop = new Properties();

		String envName = System.getProperty("env");
		Log.info("Running tests on env:  " + envName);

		String configPath;
		if (envName == null) {
			Log.warn("env is null....hence running tests on QA env");
			configPath = "./src/test/resources/config/qa.config.properties";
		} else {
			switch (envName.toLowerCase().trim()) {
			case "qa":
				configPath = "./src/test/resources/config/qa.config.properties";
				break;
			case "dev":
				configPath = "./src/test/resources/config/dev.config.properties";
				break;
			case "stage":
				configPath = "./src/test/resources/config/stage.config.properties";
				break;
			case "uat":
				configPath = "./src/test/resources/config/uat.config.properties";
				break;
			case "prod":
				configPath = "./src/test/resources/config/config.properties";
				break;

			default:
				Log.error("plz pass the right env name..." + envName);
				throw new FrameworkException("INVALID ENV NAME");
			}
		}

		try (FileInputStream ip = new FileInputStream(configPath)) {
			prop.load(ip);
		} catch (FileNotFoundException e) {
			throw new RuntimeException("config file not found: " + configPath, e);
		} catch (IOException e) {
			throw new RuntimeException("failed to load config file: " + configPath, e);
		}

		return prop;
	}

}
