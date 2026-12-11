package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddToWishListPage extends BasePage {

	/*Test Steps

	1) Launch the Chrome browser.  //BasePage Handels This
	2) Open URL: https://cloudberrystore.services- Method openApp 
	3) Maximize the browser window. // BasPage Handels 2-3
	
	// use things in testlogin method from TC2
	4) Click the My Account icon (user icon). 
	5) Click Login.
	6) Enter E-Mail Address:
	7) Enter Password:
	8) Click the Login button.
	
	// use things in testAddToCart method from TC 3
	9) Click Laptops & Notebooks from the top menu.- Method addToWishList
	10) Click Show All Laptops & Notebooks.
	11) Scroll to the product HP LP3065 and click it.
	
	//need new locators for
	12) Click Add to Wish List (heart icon).
	13) Verify a success alert message appears and contains the word “Success”.
	
	//BaseClass Covers this
	14) Close The Driver- Method closeApp
	15) Close the browser.
	*/
	
	//Constructor
	 public AddToWishListPage(WebDriver driver) {
	        
	    	super(driver);
	   
	    } // Ends Constructor
		
	
	 // Locators
	 @FindBy(xpath = "(//i[@class='fa-solid fa-heart'])[2]")
	 WebElement btn_AddToWishList;
	 
	 @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
	 WebElement alert_WishListSuccess;
	 
	 
	 
	 // Action Methods
	 public void clickAddToWishList() throws InterruptedException {
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].scrollIntoView(true);", btn_AddToWishList);
	Thread.sleep(3000);	 
	btn_AddToWishList.click();
	
	 } // ends btn_AddToWishList Method
	 
	 public String getWishListConfirmation() {
		    return alert_WishListSuccess.getText();
		} //ends getWishListConfirmation Method
	 
	 
	 
	 
} // Ends AddToWishListPage
