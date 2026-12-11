package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CompletePurchasePage extends BasePage {
	
	
/*CompletePurchase steps ------- 
1. Launch Browser (chrome) // extends BasePage covers this
2.Open URL https://cloudberrystore.services/  // extends BasePage covers this

// get locators for steps 3-7 from AddToCart Page
3. Click on Laptops and NoteBooks
4. Click on Show all Laptops and NoteBooks 
5. Select an item "HP LP3065" 
6.Set Delivery Date 
7. Click on Add to Cart 


8. Go to Checkount 
9. Login 
10.Complete Checkout forms 
11. Submit order 
12. Validate Order COnfirmation 
13.Close WebDriver  // extends BasePage covers this
14. Close Browser  // extends BasePage covers this

*/
	
	
	// Constructor
    public CompletePurchasePage(WebDriver driver) {
        
    	super(driver);
   
    } // Ends Constructor
	
	
	
	
	
	
	//Locators
	
    //Checkout and login
    @FindBy(xpath = "//a[@title='Checkout']//i[@class='fa-solid fa-share']")
    WebElement btn_Checkout;

    @FindBy(xpath = "//strong[normalize-space()='login page']")
    WebElement link_LoginPage;

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txt_Email;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txt_Password;

    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement btn_Login;
	
    // Shipping and Payment
    @FindBy(xpath = "//select[@id='input-shipping-address']")
    WebElement dropdownShippingAddress;

    @FindBy(xpath = "//button[@id='button-shipping-methods']")
    WebElement btn_ShippingMethods;

    @FindBy(xpath = "//button[@id='button-shipping-method']")
    WebElement btn_ShippingMethodContinue;

    @FindBy(xpath = "//button[@id='button-payment-methods']")
    WebElement btn_PaymentMethods;

    @FindBy(xpath = "//button[@id='button-payment-method']")
    WebElement btn_PaymentMethodContinue;
    
    // Confirm Order
    
    @FindBy(xpath = "//button[@id='button-confirm']")
    WebElement btn_ConfirmOrder;

    @FindBy(xpath = "//h1[normalize-space()='Your order has been placed!']")
    WebElement txt_OrderConfirmation;
	
	
	
	//Action Methods
	
    public void clickCheckout() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", btn_Checkout);
        Thread.sleep(1000);
        btn_Checkout.click();
    } // Ends clickCheckout Methods

    public void clickLoginPage() {
        link_LoginPage.click();
    } // ends clickLoginPage Method
    
    
    public void setEmail(String email) {
        txt_Email.sendKeys(email);
    } //Ends setEmail Method

    public void setPassword(String password) {
        txt_Password.sendKeys(password);
    } // ends setPassword Method

    public void clickLogin() {
        btn_Login.click();
    } // Ends clickLogin Method
	
    public void selectShippingAddress() {
        Select select = new Select(dropdownShippingAddress);
        select.selectByIndex(1);
    } // ends selectShippingAddress Method

    public void clickShippingMethods() {
        btn_ShippingMethods.click();
    } // ends clickShippingMethods Method

    public void clickShippingMethodContinue() throws InterruptedException {

        btn_ShippingMethodContinue.click();
        Thread.sleep(2000);

    } // ends clickShippingMethodContinue Method

    public void clickPaymentMethods() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("modal-shipping")));
        btn_PaymentMethods.click();   // keep your existing click line as it is
    }

    public void clickPaymentMethodContinue() {
        btn_PaymentMethodContinue.click();
    } //clickPaymentMethodContinue Method
	
    public void clickConfirmOrder() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", btn_ConfirmOrder);
        Thread.sleep(1000);
        btn_ConfirmOrder.click();
    } // Ends clickConfirmOrder Method 

    public boolean isOrderConfirmationDisplayed() {
        return txt_OrderConfirmation.isDisplayed();
    } // ends isConfirmationdDisplayed Method
	
	
	
}// End CompletePurchasePage
