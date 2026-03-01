package stepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import pageObjects.AddCustomerPage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;

public class Steps extends BaseClass {

	private static final Logger logger = LogManager.getLogger(Steps.class);
    //	Logger logger = LogManager.getLogger("nopCommerce");
	
	
	@Before
	public void setup() throws IOException {
		logger.info("***************Reading config properties*****************");
		
		configProp = new Properties();
		FileInputStream configPropFile = new FileInputStream("config.properties");
		configProp.load(configPropFile);
		
		String br = configProp.getProperty("browser");
		if(br.equals("chrome")) {
//			System.setProperty("webdriver.chrome.driver", configProp.getProperty("chromepath"));
			 driver=new ChromeDriver();
		}
		else if(br.equals("edge")) {
//			System.setProperty("webdriver.edge.driver", configProp.getProperty("edgepath"));
			 driver=new EdgeDriver();
		}
		else if(br.equals("firefox")) {
//			System.setProperty("webdriver.gecko.driver", configProp.getProperty("firefoxpath"));
		driver=new FirefoxDriver();
		}
		else if(br.equals("ie")) {
			//			System.setProperty("webdriver.ie.driver", configProp.getProperty("iepath"));
			 driver=new InternetExplorerDriver();
		}
		else {
			logger.info("***************No browser is defined in config.properties file*****************");
			 System.out.println("No browser is defined in config.properties file");
			 driver=new ChromeDriver();
	}
	}
	
	
@Given("User Launch Chrome browser")
public void user_launch_chrome_browser() {

	logger.info("***************Launching Chrome browser*****************");
    lp = new LoginPage(driver);
	
	
}

@When("User opens URL {string}")
public void user_opens_url(String url) {
	logger.info("***************Launching URL*****************");
	driver.get(url);   
	driver.manage().window().maximize();
}

@When("User enters Email as {string} and Password as {string}")
public void user_enters_email_as_and_password_as(String string, String string2) {
	logger.info("***************Providing login credentials*****************");
	lp.setUserName(string);
    lp.setPassword(string2);
	
	
}

@When("Click on Login")
public void click_on_login() throws InterruptedException {
	logger.info("***************clicking login*****************");
   lp.clickLogin();
   Thread.sleep(2000);
}

@Then("Page Title should be {string}")
public void page_title_should_be(String title) throws InterruptedException {
    if(driver.getPageSource().contains("Login was unsuccessful."))
   {
	   driver.close();
		logger.info("***************login passed*****************");
	   Assert.assertTrue(false);
   }
   else
   {
	   logger.info("***************login failed*****************");
	   Assert.assertEquals(title, driver.getTitle());
	  
   }
    Thread.sleep(2000);
}

@When("User click on Log out link")
public void user_click_on_log_out_link() throws InterruptedException {
	logger.info("***************logging out*****************");
    lp.clickLogout();
    Thread.sleep(3000);
}

@Then("close browser")
public void close_browser() {
   driver.quit();
}

//--------------------------------customers.feature step definitions----------------------------
@Then("User can view Dashboard")
public void user_can_view_dashboard() {
	addCust = new AddCustomerPage(driver);
	String dashboardTitle = addCust.getPageTitle();
	Assert.assertEquals("Dashboard / nopCommerce administration", addCust.getPageTitle());
	
}
@When("User click on customers Menu")
public void user_click_on_customers_menu() throws InterruptedException {
	Thread.sleep(2000);
	addCust.clickOnCustomersMenu();
}
@When("click on customers Menu Item")
public void click_on_customers_menu_item() throws InterruptedException {
	Thread.sleep(2000);
	addCust.clickOnCustomersMenuItem();
}
@When("click on Add new button")
public void click_on_add_new_button() throws InterruptedException {
	addCust.clickOnAddnew();
	Thread.sleep(1000);
}
@Then("User can view Add new customer page")
public void user_can_view_add_new_customer_page() {
	Assert.assertEquals("Add a new customer / nopCommerce administration", addCust.getPageTitle());

}
@When("User enter customer info")
public void user_enter_customer_info() throws InterruptedException {
	logger.info("***************Adding new customer*****************");	
	String email = randomString()+"@gmail.com";
	addCust.setEmail(email);	
	addCust.setPassword("test123");
	addCust.setFirstName("Salma");
	Thread.sleep(3000);
	addCust.setLastName("Shaik");

	addCust.setGender("Female");
	Thread.sleep(2000);
	
	addCust.setCompanyName("busyQA");
	Thread.sleep(1000);
	addCust.setTaxExempt(true);
	
	// Registered - default
	// The customer cannot be in both 'Guests' and 'Registered' customer roles
	// Add the customer to 'Guests' or 'Registered' customer role
	addCust.setCustomerRoles("Administrators");
	Thread.sleep(2000);

	addCust.setManagerOfVendor("Vendor 2");
	Thread.sleep(3000);
	addCust.setActivebtn(true);
	addCust.setAdminContent("This is for testing....");
	
}

@When("click on Save button")
public void click_on_save_button() throws InterruptedException {
	logger.info("***************saving customer data*****************");
	addCust.clickOnSave();
	Thread.sleep(3000);
}
@Then("User can view confirmation message {string}")
public void user_can_view_confirmation_message(String string) {
//    Assert.assertTrue(driver.getPageSource().contains("The new customer has been added successfully."));
	Assert.assertTrue(driver.findElement(By.tagName("body")).getText()
	        .contains("The new customer has been added successfully"));
}
//--------------------verify by email id----------------------

@When("Enter customer EMail")
public void enter_customer_e_mail() {
	logger.info("***************searching customer by email*****************");
	searchCust = new SearchCustomerPage(driver);
	searchCust.setEmail("victoria_victoria@nopCommerce.com");
	
}
@When("Click on search button")
public void click_on_search_button() throws InterruptedException {
	searchCust.clickSearch();
	Thread.sleep(3000);
	
}

@Then("User should found Email in the Search table")
public void user_should_found_email_in_the_search_table() {
    boolean status = searchCust.searchCustomerByEmail("victoria_victoria@nopCommerce.com");
    Assert.assertEquals(true, status);
}
//------------------------verify by name----------------------
@When("Enter customer FirstName")
public void enter_customer_first_name() {
	logger.info("***************searching customer by name*****************");
	searchCust = new SearchCustomerPage(driver);
	searchCust.setFirstName("Victoria");
}
@When("Enter customer LastName")
public void enter_customer_last_name() {
	searchCust.setLastName("Terces");
}
@Then("User should found Name in the Search table")
public void user_should_found_name_in_the_search_table() {
	 boolean status =searchCust.searchCustomerByName("Victoria Terces");
	 Assert.assertEquals(true, status);
}






}
