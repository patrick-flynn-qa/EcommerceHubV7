package testCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.AccountPage;
import pageObjects.HomePage;
import pageObjects.LogInPage;
import testBase.BaseClass;

import org.testng.AssertJUnit;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TC02Login extends BaseClass {
private static final Logger logger = LogManager.getLogger(TC02Login.class);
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


	
			
			
			
			
@Test(groups = {"sanity", "regression"})
public void testLogin() {

    try {
        logger.debug("Starting TC02 - Login");

        // Navigate to Login page
        HomePage hp = new HomePage(getDriver());
        logger.info("Home page object initialized");

        hp.clickMyAccount();
        logger.debug("Clicked My Account dropdown");

        hp.clickLogin();
        logger.info("Navigated to Login page");

        // Enter login credentials
        LogInPage lp = new LogInPage(getDriver());

        lp.setEmail("pflynnr@gmail.com");
        logger.debug("Email entered");

        lp.setPassword("Cloudberry26!");
        logger.debug("Password entered");

        lp.clickLogin();
        logger.info("Login button clicked");

        lp.waitForPageReady();
        logger.debug("Login page transition completed");

        // Verify successful login
        AccountPage ap = new AccountPage(getDriver());

        boolean status = ap.getMyAccountConfirmation().isDisplayed();

        AssertJUnit.assertTrue(status);

        logger.info("TC02 - Login PASSED");

    } catch (AssertionError e) {
        logger.error("TC02 - Login FAILED: Account confirmation was not displayed", e);
        throw e;

    } catch (Exception e) {
        logger.error("Unexpected error during TC02 - Login", e);
        throw e;
    }
} //ends testLogin Method	
		
		
			
			
		
		
	

}// Closes Class
