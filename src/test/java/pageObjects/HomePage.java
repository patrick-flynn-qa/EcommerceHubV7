package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {
// Constructors

	// once we used extend we are inheriting the driver
	// from BasePage through all the project	
public HomePage(WebDriver driver)
{
	

	super(driver);
	
	
	
} // Ends HomePage Constructor
	
	

// Locators these are found by using your action methods

//Link My Account- xpath: //i[@class='fa-solid fa-user']
@FindBy(xpath = "//i[@class='fa-solid fa-user']")
WebElement link_MyAccount;	


// Link Login- xpath: //a[normalize-space()='Login']
@FindBy(xpath = "//a[normalize-space()='Login']")
WebElement link_Login;

/*
 * the above xpaths were found in previous testcase pasted below
 * 
 * //3) Click on 'My Account' dropdown //button[@id='login'] xpath format to
 * search by attribute //i[@class='fa-solid fa-user'] is the needed path
 * driver.findElement(By.xpath("//i[@class='fa-solid fa-user']")).click();
 * 
 * //adding xpath by attribute for practice //find by attribute syntax =
 * //tagName[text()='Exact Text'] //needed xpath is //span[text()='My Account']
 * 
 * // 4) Click 'Login'
 * driver.findElement(By.xpath("//a[normalize-space()='Login']")).click();
 */
	
	
	
	
	
	
// Action Methods	
	public void clickMyAccount()
	{
		link_MyAccount.click();
	} // ends click my account method
	
	public void clickLogin()
	{
		link_Login.click();
		
	} // ends click login method
	
	
	
	
	
	
	
	
	
} // Ends HomePage Class
