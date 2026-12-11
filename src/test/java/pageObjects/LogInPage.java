package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogInPage extends BasePage {

//Constructors	
	public LogInPage(WebDriver driver)
	{
		

		super(driver);
		
	} // Ends LogInPage Constructor
	
	
//Locators
	
// found buy using login steps from previous class pasted below
//then removed later for readability	
	
		
		@FindBy(xpath = "//input[@id='input-email']")
	     WebElement txt_Email; 
		
		@FindBy(xpath = "//input[@id='input-password']")
		WebElement txt_Password;
		
		@FindBy(xpath = "//button[normalize-space()='Login']")
		WebElement btn_Login;
	
	
// Action Methods	
	
	public void setEmail(String email)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='input-email']")));
		txt_Email.sendKeys(email);
		
	} // ends set email method
	
	
	public void setPassword(String Password)
	{
		txt_Password.sendKeys(Password);
	} // ends set Password method
	
	
	public void clickLogin()
	{
		btn_Login.click();
	} // ends click Login btn method
	
	
	
	
	
	
	
} // Ends LogInPage Class
