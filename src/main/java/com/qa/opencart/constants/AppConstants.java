package com.qa.opencart.constants;

import java.util.List;

public class AppConstants {
	
	public static final int DEFAULT_SHORT_TIME_OUT = 5;
	public static final int DEFAULT_MEDIUM_TIME_OUT = 10;
	public static final int DEFAULT_LONG_TIME_OUT = 20;
	

	public static final String LOGIN_PAGE_TITLE = "Account Login";
	public static final String ACCOUNTS_PAGE_TITLE = "My Account";
	
	public static final int ACCOUNTS_PAGE_HEADERS_COUNT = 4;


	public static final String LOGIN_PAGE_FRACTION_URL = "route=account/login";
		
	
	public static final List<String> EXPECTED_ACC_PAGE_HEADERS_LIST = List.of("My Account", "My Orders", "My Affiliate Account", "Newsletter");
	
	public static final String USER_REGISTER_SUCCESS_MESSG = "Your Account Has Been Created!";
	
	public static final String LOGIN_ERROR_MESSAGE = "Warning: No match for E-Mail Address and/or Password.";


	//************sheet names**********//
	public static final String REG_SHEET_NAME = "register";
	public static final String SEARCH_SHEET_NAME = "search";


	//************pause/sleep durations (millis)**********//
	public static final int MENU_HOVER_PAUSE_TIME_MILLIS = 1500;
	public static final int MULTI_LEVEL_MENU_HOVER_PAUSE_TIME_MILLIS = 1000;
	public static final int ELEMENT_FLASH_INTERVAL_MILLIS = 20;


	public static final String INVALID_BROWSER_MESSAGE = "=====please pass the right browser name===";


	// Number of attempts for tests that retry internally (via a loop in the test method)
	// instead of TestNG's IRetryAnalyzer, which misreports retry-exhausted failures as skipped.
	public static final int LOGIN_TEST_MAX_ATTEMPTS = 4;

}
