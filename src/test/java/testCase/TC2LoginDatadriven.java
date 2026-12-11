package testCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.AccountPage;
import pageObjects.HomePage;
import pageObjects.LogInPage;
import testBase.BaseClass;
import utilities.DataProviders;

import org.testng.AssertJUnit;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.DataProviders;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TC2LoginDatadriven extends BaseClass {
private static final Logger logger = LogManager.getLogger(TC2LoginDatadriven.class);
		/*
		Test case - TC02_Login steps
		---------
		1) Launch Chrome browser
		2) Open URL: https://cloudberrystore.services/
		3) Click on 'My Account' dropdown
		4) Click 'Login'
		5) Enter valid Email and Password
		6) Click 'Login' button
		7) Verify successful login
		8) Close the browser
		*/


		
	
@Test(groups = {"sanity", "regression", "data"},
dataProvider = "LoginData",
dataProviderClass = DataProviders.class)
void testLogin(String email, String pwd) {

try {
  logger.debug("Starting data-driven login test");
  logger.info("Testing login for email: {}", email);

  // Navigate to Login page
  HomePage hp = new HomePage(getDriver());
  logger.debug("Home page object initialized");

  hp.clickMyAccount();
  logger.debug("Clicked My Account");

  hp.clickLogin();
  logger.info("Navigated to Login page");

  // Enter login credentials
  LogInPage lp = new LogInPage(getDriver());

  lp.setEmail(email);
  logger.debug("Email entered");

  lp.setPassword(pwd);
  logger.debug("Password entered");

  lp.clickLogin();
  logger.info("Login submitted");

  // Verify successful login
  AccountPage ap = new AccountPage(getDriver());

  boolean status = ap.getMyAccountConfirmation().isDisplayed();

  AssertJUnit.assertTrue(status);

  logger.info("Login successful for email: {}", email);

  // Logout after successful login
  if (status == true) {
      ap.clickLogout();
      logger.info("Logout successful for email: {}", email);
  }

} catch (AssertionError e) {
  logger.error("Data-driven login FAILED for email: {}", email, e);
  throw e;

} catch (Exception e) {
  logger.error("Unexpected error during data-driven login for email: {}", email, e);
  throw e;
}

} // ends test login Method
		
		//displays boolean result
		//System.out.println(status);
		
		//to tell if test case passed
		/*
		 * if(status == true) { System.out.println("Test case - TC02_Login Passed"); }
		 * 
		 * else { System.out.println("Test case - TC02_Login Failed"); }
		 */
		
	
	

}// Closes Class
