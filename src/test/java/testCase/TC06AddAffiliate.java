package testCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddAffiliatePage;
import pageObjects.HomePage;
import pageObjects.LogInPage;
import testBase.BaseClass;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TC06AddAffiliate extends BaseClass {
private static final Logger logger = LogManager.getLogger(TC06AddAffiliate.class);
	
@Test(groups = {"regression"})
void testAddAffiliate() throws InterruptedException {

    try {
        logger.debug("Starting TC06 - Add Affiliate");

        // Steps 4-8: Login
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

        Thread.sleep(5000);
        logger.debug("Waited 5 seconds after login");

        // Steps 9-15: Affiliate form
        AddAffiliatePage aap = new AddAffiliatePage(getDriver());
        logger.info("Add Affiliate page object initialized");

        aap.clickAffiliate();
        logger.debug("Navigated to Affiliate page");

        aap.setCompany("CloudBerry");
        logger.debug("Company name entered");

        aap.setWebsite("https://cloudberrystore.services");
        logger.debug("Website entered");

        aap.setTaxId("123456");
        logger.debug("Tax ID entered");

        aap.clickChequePayment();
        logger.debug("Selected cheque payment");

        aap.setChequePayee("Frank Castle");
        logger.debug("Cheque payee entered");

        aap.clickContinue();
        logger.info("Submitted Affiliate form");

        Thread.sleep(3000);
        logger.debug("Waited 3 seconds after form submission");

        // Step 16: Verify success message
        String actualMessage = aap.getSuccessMessage();
        logger.info("Affiliate confirmation message: {}", actualMessage);

        AssertJUnit.assertTrue(actualMessage.contains("Success"));

        logger.info("TC06 - Add Affiliate PASSED");

    } catch (AssertionError e) {
        logger.error("TC06 - Add Affiliate FAILED: Success message was not displayed", e);
        throw e;

    } catch (Exception e) {
        logger.error("Unexpected error during TC06 - Add Affiliate", e);
        throw e;
    }
} // ends testAddAffiliate method
	
	
	
	
	
} // TC06AddAffiliate Class
