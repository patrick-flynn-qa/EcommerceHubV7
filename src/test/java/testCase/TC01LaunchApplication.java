package testCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

import org.testng.AssertJUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TC01LaunchApplication extends BaseClass {
private static final Logger logger = LogManager.getLogger(TC01LaunchApplication.class);
		/*
		Test case steps
		---------
		1)Launch Chrome browser
		2) Open URL: https://cloudberrystore.services/
		3) Validate page title = "Your store of fun"
		4) Close browser
		*/

		
@Test(groups = {"sanity", "regression"})
public void testLaunchApplication() {

    try {
        logger.debug("Starting TC01 - Launch Application");

        HomePage hp = new HomePage(getDriver());
        logger.info("Home page object initialized");

        String title = getDriver().getTitle();
        logger.info("Application page title: {}", title);

        AssertJUnit.assertEquals(title, "Your store of fun");

        logger.info("TC01 - Launch Application PASSED");

    } catch (AssertionError e) {
        logger.error("TC01 - Launch Application FAILED: Page title did not match", e);
        throw e;

    } catch (Exception e) {
        logger.error("Unexpected error during TC01 - Launch Application", e);
        throw e;
    }
} // end testLaunchApplication method
		
		
		
} // Ends TC01LaunchApplication Class