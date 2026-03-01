package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.*;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddCustomerPage {

	public WebDriver ldriver;
	public AddCustomerPage(WebDriver rdriver)
	{
	    ldriver = rdriver;
	    PageFactory.initElements(rdriver, this);
	}
	By lnkCustomers_menu = By.xpath("//p[normalize-space()='Customers']//i[contains(@class,'right fas fa-angle-left')]");
	By lnkCustomers_menuitem = By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]");

	By btnAddnew = By.xpath("//a[normalize-space()='Add new']");   
	
	By txtEmail = By.xpath("//input[@id='Email']");          //email
	By txtPassword = By.xpath("//input[@id='Password']");//password
	By txtFirstName = By.xpath("//input[@id='FirstName']");//first name
	By txtLastName = By.xpath("//input[@id='LastName']");//last name
	By rdMaleGender = By.id("Gender_Male");//gender
	By rdFemaleGender = By.id("Gender_Female");//gender
	By txtCompanyName = By.xpath("//input[@id='Company']");//company name
	
	By taxExempt = By.xpath("//input[@id='IsTaxExempt']");//tax exempt check box
	By txtcustomerRoles = By.xpath("//input[@role='searchbox']");//customer roles drop down

	By lstitemAdministrators = By.xpath("//li[contains(text(),'Administrators')]");  //customer roles drop down
	By lstitemRegistered = By.xpath("//li[contains(text(),'Forum Moderators')]");//customer roles drop down
	By lstitemForumModerators = By.xpath("//li[contains(text(),'Registered')]");//customer roles drop down
	By lstitemGuests = By.xpath("//li[contains(text(),'Guests')]");//customer roles drop down
	By lstitemVendors = By.xpath("//li[contains(text(),'Vendors')]");//customer roles drop down

	By drpmgrOfVendor = By.xpath("//*[@id='VendorId']");//manager of vendor
	//span[@id='select2-VendorId-container'] 
	//div[@id='class='col-md-9'][1]

//	By txtDob = By.xpath("//input[@id='DateOfBirth']");

    By activebtn = By.xpath("//input[@id='Active']");
	By txtAdminContent = By.xpath("//textarea[@id='AdminComment']");

	By btnSave = By.xpath("//button[@name='save']");
	
	//Action methods
	
	public String getPageTitle() {
	    return ldriver.getTitle();
	}
	public void clickOnCustomersMenu() {
	    ldriver.findElement(lnkCustomers_menu).click();
	}

	public void clickOnCustomersMenuItem() {
	    ldriver.findElement(lnkCustomers_menuitem).click();
	}

	public void clickOnAddnew() {
	    ldriver.findElement(btnAddnew).click();
	}

	public void setEmail(String email) {
	    ldriver.findElement(txtEmail).sendKeys(email);
	}

	public void setPassword(String password) {
	    ldriver.findElement(txtPassword).sendKeys(password);
	}

	public void setCustomerRoles(String role) throws InterruptedException
	{
//	    if (!role.equals("Vendors"))   // If role is vendors should not delete Registered as per requirement
//	    {
//	        ldriver.findElement(By.xpath("//*[@id=\"SelectedCustomerRoleIds_taglist\"]/li/span[1]")).click();
//	    }
//
	    ldriver.findElement(txtcustomerRoles).click();

	    WebElement listitem;

	    Thread.sleep(3000);

	    if (role.equals("Administrators"))
	    {
	        listitem = ldriver.findElement(lstitemAdministrators);
	    }
	    else if (role.equals("Guests"))
	    {
	        listitem = ldriver.findElement(lstitemGuests);
	        
	    }
	    else if (role.equals("Forum Moderators"))
	    {
	        listitem = ldriver.findElement(lstitemForumModerators);
	    }
	    else if (role.equals("Registered"))
	    {
	        listitem = ldriver.findElement(lstitemRegistered);
	    }
	    else
	    {
	        listitem = ldriver.findElement(lstitemVendors);
	    }

	    Thread.sleep(3000);
	    listitem.click();
	    ldriver.findElement(txtcustomerRoles).sendKeys(Keys.ESCAPE);
	    
//	    JavaScriptExecutor js = (JavaScriptExecutor)ldriver;
//	    js.executeScript("arguments[0].click();", listitem);
	}
	public void setManagerOfVendor(String value)
	{
	    Select drp = new Select(ldriver.findElement(drpmgrOfVendor));
	    drp.selectByVisibleText(value);
	}

	public void setGender(String gender)
	{
	    if (gender.equals("Male"))
	    {
	        ldriver.findElement(rdMaleGender).click();
	    }
	    else if (gender.equals("Female"))
	    {
	        ldriver.findElement(rdFemaleGender).click();
	    }
	    else
	    {
	        ldriver.findElement(rdMaleGender).click(); // Default
	    }
	}
	public void setFirstName(String fname)
	{
	    ldriver.findElement(txtFirstName).sendKeys(fname);
	}

	public void setLastName(String lname)
	{
	    ldriver.findElement(txtLastName).sendKeys(lname);
	}

//	public void setDob(String dob)
//	{
//	    ldriver.findElement(txtDob).sendKeys(dob);
//	}

	public void setCompanyName(String comname)
	{
	    ldriver.findElement(txtCompanyName).sendKeys(comname);
	}
	
    public void setTaxExempt(boolean value) {
	WebElement checkbox = ldriver.findElement(taxExempt);
	if (!checkbox.isSelected()) {
		checkbox.click();
	}

    }
    
    public void setActivebtn(boolean value) {
    		WebElement checkbox = ldriver.findElement(activebtn);
    		if (!checkbox.isSelected()) {
				checkbox.click();
			}
    }
	public void setAdminContent(String content)
	{
	    ldriver.findElement(txtAdminContent).sendKeys(content);
	}
	public void clickOnSave() 
	{
	    ldriver.findElement(btnSave).click();
	}
	
}
