package testCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddToCartPage;
import pageObjects.AddToWishListPage;
import pageObjects.HomePage;
import pageObjects.LogInPage;
import testBase.BaseClass;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TC05AddToWishList extends BaseClass {
private static final Logger logger = LogManager.getLogger(TC05AddToWishList.class);
	
	// Step 1 Login (form login method used in TC2 Login
		
@Test(groups = {"regression"})
void testAddToWishList() throws InterruptedException {

    try {
        logger.debug("Starting TC05 - Add To Wish List");

        // Step 1: Login
        HomePage hp = new HomePage(getDriver());
        logger.info("Home page object initialized");

        hp.clickMyAccount();
        logger.debug("Clicked My Account");

        hp.clickLogin();
        logger.info("Navigated to Login page");

        LogInPage lp = new LogInPage(getDriver());

        lp.setEmail("pflynnr@gmail.com");
        logger.debug("Email entered");

        lp.setPassword("Cloudberry26!");
        logger.debug("Password entered");

        lp.clickLogin();
        logger.info("Login submitted");

        // Inserted for troubleshooting navigation error
        Thread.sleep(5000);
        logger.debug("Waited 5 seconds after login");

        // Step 2: Navigate to HP LP3065
        AddToCartPage acp = new AddToCartPage(getDriver());
        logger.info("Add To Cart page object initialized");

        acp.clickLaptopsAndNotebooks();
        logger.debug("Clicked Laptops and Notebooks");

        acp.clickShowAllLaptops();
        logger.debug("Clicked Show All Laptops and Notebooks");

        acp.clickHPProduct();
        logger.info("Selected HP LP3065 product");

        // Step 3: Add product to Wish List
        AddToWishListPage awp = new AddToWishListPage(getDriver());
        logger.info("Add To Wish List page object initialized");

        awp.clickAddToWishList();
        logger.info("Clicked Add to Wish List");

        // Added to slow down navigation
        Thread.sleep(5000);
        logger.debug("Waited 5 seconds after adding product to Wish List");

        // Step 4: Verify success message
        String actualMessage = awp.getWishListConfirmation();
        logger.info("Wish List confirmation message: {}", actualMessage);

        if (actualMessage.contains("Success")) {
            AssertJUnit.assertTrue(true);
            logger.info("TC05 - Add To Wish List PASSED");
        } else {
            logger.error("TC05 - Add To Wish List FAILED: Confirmation message did not contain Success");
            AssertJUnit.assertTrue(false);
        }

    } catch (AssertionError e) {
        logger.error("TC05 - Add To Wish List FAILED: Assertion error", e);
        throw e;

    } catch (Exception e) {
        logger.error("Unexpected error during TC05 - Add To Wish List", e);
        throw e;
    }
} // ends testAddToWishList Method
	
	
	
	
} //ends TC05AddToWishList Class
