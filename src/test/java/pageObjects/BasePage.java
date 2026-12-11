package pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	// Constructors
	// Base page takes reused code and impliments in one spot so it
	// does not have to continuiously retyped

	// in this project the driver needs to be public
	public WebDriver driver;

	public BasePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	} // Ends LogInPage Constructor

	
	
	// The Below block comment explains how we initialize the driver
	// using page factory.

	/*
	 * //WebDriver driver; public BasePage(WebDriver driver) { //This passed driver
	 * is assigned to the instance variable driver // This allows the class and its
	 * subclasses to use it for browser interactions.
	 * 
	 * 
	 * this.driver = driver; PageFactory.initElements(driver, this);
	 * 
	 * The above line initializes the web elements defined in the class using
	 * Selenium's PageFactory.
	 * 
	 * PageFactory.initElements() tells Selenium to scan the current class (this)
	 * for any @FindBy annotations and connect them to actual elements on the page
	 * using the provided driver.
	 */

	// Locators
	
	
	

	// Action Methods

	// Action Methods
	public void waitForPageReady() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    wait.ignoring(NoSuchWindowException.class).until(d -> {
	        String handle = d.getWindowHandles().iterator().next();
	        d.switchTo().window(handle);
	        return ((JavascriptExecutor) d)
	            .executeScript("return document.readyState").equals("complete");
	    });
	}
	
	
} // Ends BasePage Class
