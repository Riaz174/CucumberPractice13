package Stepdefinition13;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.After;
import cucumber.api.java.Before;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class ContactUsFunction {
	public WebDriver driver;
	@Before("@Adhoc")
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\riaz_\\eclipse-workspace\\CucumberPractice13\\Driver\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("https://protrainingtech.com/");
		driver.manage().window().maximize();
		}
	@After("@Adhoc")
	public void teardown() {
		driver.close();
		}
	@Before("@Function")
	public void setupFunction() {
		System.out.println("This is to show before function tag");
		//We are not opening the browser
		/*System.setProperty("webdriver.chrome.driver", "C:\\Users\\riaz_\\eclipse-workspace\\CucumberPractice13\\Driver\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.navigate().to("https://protrainingtech.com/");
		driver.manage().window().maximize();
		*/}
	@After("@Function")
	public void teardownFunction() {
		System.out.println("This is to show After function tag");
		//We are not closing the driver as it was not opened.
		//driver.close();
		}
	
	@Given("^User navigate to the protraining\\.com$")
	public void user_navigate_to_the_protraining_com() throws Throwable {
		System.out.println("This to navigate to site");
		}

	@When("^User clicks the contact link$")
	public void user_clicks_the_contact_link() throws Throwable {
		System.out.println("Clicks the contact link");
	    }

	@Then("^User sees join us form displays$")
	public void user_sees_join_us_form_displays() throws Throwable {
		System.out.println("Form is displayed");
	    }

	@When("^User clicks the register button$")
	public void user_clicks_the_register_button() throws Throwable {
	    }

	@Then("^User is able to see the validation error$")
	public void user_is_able_to_see_the_validation_error() throws Throwable {
	    }
	@When("^User enter the name \"([^\"]*)\"$")
	public void user_enter_the_name(String arg1) throws Throwable {
		System.out.println("Name is" + arg1);
	    }

	@Then("^User will see \"([^\"]*)\"$")
	public void user_will_see(String arg1) throws Throwable {
	    }

	public void user_will_see_Id(int digited) throws Throwable {
		System.out.println("Id is " + digited);
		
	    }



}
