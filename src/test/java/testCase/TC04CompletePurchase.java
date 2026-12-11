package testCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddToCartPage;
import pageObjects.CompletePurchasePage;
import testBase.BaseClass;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TC04CompletePurchase extends BaseClass {
private static final Logger logger = LogManager.getLogger(TC04CompletePurchase.class);

@Test(groups = {"sanity", "regression"})
void testCompletePurchase() throws InterruptedException {

    try {
        logger.debug("Starting TC04 - Complete Purchase");

        // Step 1: Add product to cart
        AddToCartPage acp = new AddToCartPage(getDriver());
        logger.info("Add To Cart page object initialized");

        acp.clickLaptopsAndNotebooks();
        logger.debug("Clicked Laptops and Notebooks");

        acp.clickShowAllLaptops();
        logger.debug("Clicked Show All Laptops and Notebooks");

        acp.clickHPProduct();
        logger.info("Selected HP LP3065 product");

        // Delivery date logic
        LocalDate currentDate = LocalDate.now();
        LocalDate deliveryDate = currentDate.plusDays(5);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM dd yyyy");

        logger.debug("Current Date: {}", currentDate.format(formatter));
        logger.debug("Delivery Date: {}", deliveryDate.format(formatter));

        acp.setDeliveryDate(deliveryDate.toString());
        logger.info("Delivery date entered successfully");

        acp.clickAddToCart();
        logger.info("Product added to cart");

        // Step 2: Proceed to checkout
        CompletePurchasePage cpp = new CompletePurchasePage(getDriver());
        logger.info("Complete Purchase page object initialized");

        cpp.clickCheckout();
        logger.info("Proceeded to checkout");

        // Step 3: Login
        cpp.clickLoginPage();
        logger.debug("Navigated to login page");

        cpp.setEmail("pflynnr@gmail.com");
        logger.debug("Email entered");

        cpp.setPassword("Cloudberry26!");
        logger.debug("Password entered");

        cpp.clickLogin();
        logger.info("Login submitted");

        // Step 4: Complete shipping and payment
        cpp.selectShippingAddress();
        logger.info("Shipping address selected");

        cpp.clickShippingMethods();
        logger.debug("Shipping methods opened");

        cpp.clickShippingMethodContinue();
        logger.info("Shipping method confirmed");

        cpp.clickPaymentMethods();
        logger.debug("Payment methods opened");

        cpp.clickPaymentMethodContinue();
        logger.info("Payment method confirmed");

        // Step 5: Confirm order
        cpp.clickConfirmOrder();
        logger.info("Order confirmation submitted");

        boolean status = cpp.isOrderConfirmationDisplayed();

        AssertJUnit.assertTrue(status);

        logger.info("TC04 - Complete Purchase PASSED");

    } catch (AssertionError e) {
        logger.error("TC04 - Complete Purchase FAILED: Order confirmation was not displayed", e);
        throw e;

    } catch (Exception e) {
        logger.error("Unexpected error during TC04 - Complete Purchase", e);
        throw e;
    }
} // Ends testComplete purchase method
	
	
	
	
} // TC04CompletePurchase class

