package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddAffiliatePage extends BasePage{

	/*
	 *Test Case: TC06 – Add Affiliate
Test Steps
Extend BasePage Here to Initialize the driver

//BaseClass will cover this in the TC6 we will make
1) Launch the Chrome browser.
2) Open URL:https://cloudberrystore.services
3) Maximize the browser window.

//Uses HomePage methods
4) Click the My Account icon (user icon).
5) Click Login.

//Uses LoginPage Methods
6) Enter E-Mail Address:
7) Enter Password:
8) Click the Login button.

//Uses Locators from our original TC6
9) Scroll to and click on the Affiliate link.- addAffiliate
10) Clear and enter Company Name:
CloudBerry or Any name
11) Clear and enter Website:
any website
12) Clear and enter Tax ID:
123456
13) Clear and enter Cheque Payee Name:
Any Name
14) Scroll to see the delivery info agree button
//note this step is only done once and doesn't appear again
and click it. 
15) Click the Continue button.
16) Verify a success alert message is displayed confirming 
affiliate registration.

//BaseClass will cover this in the TC6 we will make
17) Close WebDriver- appClose
driver.close();

18) Close Browser
driver.quit();

*/
	
	// Constructor
	 public AddAffiliatePage (WebDriver driver) {
	        
	    	super(driver);
	   
	    } // Ends Constructor
	
	//Locators
	 @FindBy(xpath = "//a[normalize-space()='Affiliate']")
	 WebElement link_Affiliate;
	 
	 @FindBy(xpath = "//input[@id='input-company']")
	 WebElement txt_Company;
	 
	 @FindBy(xpath = "(//input[@id='input-website'])[1]")
	 WebElement txt_Website;
	 
	 @FindBy(xpath = "//input[@id='input-tax']")
	 WebElement txt_Taxid;
	 
	 @FindBy(xpath = "//label[normalize-space()='Cheque']")
	 WebElement lbl_ChequePayment;
	 
	 @FindBy(xpath = "//input[@id='input-cheque']")
	 WebElement txt_ChequePayee;
	 
	 @FindBy(xpath = "//button[normalize-space()='Continue']")
	 WebElement btn_Continue;
	 
	 @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
	 WebElement lbl_SuccessMessage;
	 
	 
	 
	 
	// Action Methods 
	 public void clickAffiliate() throws InterruptedException {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].scrollIntoView(true);", link_Affiliate);
		    Thread.sleep(3000);
		    link_Affiliate.click();
		} // ends clickAffiliate method
	 
	 public void setCompany(String company) {
		    txt_Company.clear();
		    txt_Company.sendKeys(company);
		} // ends setCompany method

		public void setWebsite(String website) {
		    txt_Website.clear();
		    txt_Website.sendKeys(website);
		} // ends setWebsite method

		public void setTaxId(String taxId) {
		    txt_Taxid.clear();
		    txt_Taxid.sendKeys(taxId);
		} // ends setTaxId method

		public void setChequePayee(String payee) {
		    txt_ChequePayee.clear();
		    txt_ChequePayee.sendKeys(payee);
		} // setChequePayee method
		
		public void clickChequePayment() {
		    lbl_ChequePayment.click();
		}

		public void clickContinue() throws InterruptedException {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].scrollIntoView(true);", btn_Continue);
		    Thread.sleep(2000);
		    btn_Continue.click();
		}
	 
		public String getSuccessMessage() {
		    return lbl_SuccessMessage.getText();
		}
	 
	 

} //Ends AddAffiliate Page

