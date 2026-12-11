package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.AssertJUnit;

public class AccountPage extends BasePage {

	//Constructors
	public AccountPage(WebDriver driver)
	{
		

		super(driver);
		
	} // Ends Account Page Constructor
		
		
	// Locators
		
		// the locators needed are found on other test cases
		// then removed for readability
		// 7) Verify successful login
				//boolean status = driver.findElement(By.xpath("//h1[normalize-space()='My Account']")).isDisplayed();
				//AssertJUnit.assertTrue(status);
		
		@FindBy(xpath = "//h1[normalize-space()='My Account']")
		WebElement confirmationtxt_MyAccount;
		
		@FindBy(xpath = "//li[@class='list-inline-item']//i[@class='fa-solid fa-caret-down']")
		WebElement link_MyAccountDropdown;

		@FindBy(xpath = "//a[@class='dropdown-item'][normalize-space()='Logout']")
		WebElement link_Logout;
		
	//Action Methods	
		public WebElement getMyAccountConfirmation()
		{
			//used return because we want 
			//to get the text from the page
			return confirmationtxt_MyAccount;
		
		
		} //ends MyAccountConfirmation Method
		
		public void clickLogout() {
		    link_MyAccountDropdown.click();
		    link_Logout.click();
		} // Ends clickLogout Method
		
	
	
} // Ends AccountPage Class
