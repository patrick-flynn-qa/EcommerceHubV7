package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToCartPage extends BasePage {
	
	//Constructor
	public AddToCartPage(WebDriver driver)
	{
		

		super(driver);
		
	} // Ends LogInPage Constructor
	
	
	
	//Locators
	// these were found in the original add to cart case:
	// ThirdTestCaseAddToCart
	
	@FindBy(xpath = "//a[normalize-space()='Laptops & Notebooks']")
	WebElement link_LaptopsAndNotebooks;
	
	@FindBy(xpath = "//a[normalize-space()='Show All Laptops & Notebooks']")
	WebElement link_ShowAllLaptops;
	
	@FindBy(xpath = "//div[@class='description']//a[contains(text(),'HP LP3065')]")
	WebElement link_HPProduct;
	
	@FindBy(xpath = "//input[@id='input-option-225']")
	WebElement txt_DeliveryDate;

	@FindBy(xpath = "//button[@id='button-cart']")
	WebElement btn_AddToCart;

	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
	WebElement alert_AddToCartSuccess;
	
	
	//Action Methods
	
	public void clickLaptopsAndNotebooks()
	{
		link_LaptopsAndNotebooks.click();
	} // ends LaptopsAndNotebooks action method
	
	public void clickShowAllLaptops()
	{
	    link_ShowAllLaptops.click();
	} // ends ShowAllLaptops

	public void clickHPProduct() throws InterruptedException {
	    Thread.sleep(3000);

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", link_HPProduct);
	    Thread.sleep(2000);
	    link_HPProduct.click();
	}
	
	// ends HPProduct action method
	
	public void setDeliveryDate(String date)
	{
	    txt_DeliveryDate.sendKeys(date);
	} // ends DeliveryDate Method

	public void clickAddToCart() throws InterruptedException
	{
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", btn_AddToCart);

	    Thread.sleep(1000);

	    btn_AddToCart.click();
	} // ends btn_AddToCart Method

	public String getAddToCartConfirmation()
	{
	    return alert_AddToCartSuccess.getText();
	} // ends AddTocartSuccess Method
	
	
	

} //Ends AddToCartClass
