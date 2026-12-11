package testCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddToCartPage;
import testBase.BaseClass;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class TC03AddToCart extends BaseClass {
private static final Logger logger = LogManager.getLogger(TC03AddToCart.class);
	
	
@Test(groups = {"sanity", "regression"})
void testAddToCart() throws InterruptedException {

    try {
        logger.debug("Starting TC03 - Add To Cart");

        AddToCartPage acp = new AddToCartPage(getDriver());
        logger.info("Add To Cart page object initialized");

        // Click on Laptops and Notebooks
        acp.clickLaptopsAndNotebooks();
        logger.debug("Clicked Laptops and Notebooks");

        // Click on Show All Laptops and Notebooks
        acp.clickShowAllLaptops();
        logger.debug("Clicked Show All Laptops and Notebooks");

        // Select HP LP3065
        acp.clickHPProduct();
        logger.info("Selected HP LP3065 product");

        // Set Delivery Date
        LocalDate currentDate = LocalDate.now();
        LocalDate deliveryDate = currentDate.plusDays(5);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM dd yyyy");

        logger.debug("Current Date: {}", currentDate.format(formatter));
        logger.debug("Delivery Date: {}", deliveryDate.format(formatter));

        acp.setDeliveryDate(deliveryDate.toString());
        logger.info("Delivery date entered successfully");

        // Click Add to Cart
        acp.clickAddToCart();
        logger.info("Clicked Add to Cart");

        // Verify item added to cart successfully
        String actualMessage = acp.getAddToCartConfirmation();
        logger.info("Add to Cart confirmation message: {}", actualMessage);

        if (actualMessage.contains("Success")) {
            AssertJUnit.assertTrue(true);
            logger.info("TC03 - Add To Cart PASSED");
        } else {
            logger.error("TC03 - Add To Cart FAILED: Confirmation message did not contain Success");
            AssertJUnit.assertTrue(false);
        }

    } catch (AssertionError e) {
        logger.error("TC03 - Add To Cart FAILED: Assertion error", e);
        throw e;

    } catch (Exception e) {
        logger.error("Unexpected error during TC03 - Add To Cart", e);
        throw e;
    }

		
	} // Ends testAddToCart
	
	
} // ends add to cart test case class
