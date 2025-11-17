package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {

	WebDriver driver;
	LoginPage login;

	@Given("user is on the login page")
	public void user_is_on_the_login_page()

	{
		driver = new ChromeDriver();
		driver.get("https://staging-admin.parkengage.com/");
		login = new LoginPage(driver);
	}

	@When("users enter valid username and password")
	public void users_enter_valid_username_and_password()

	{
		login.enterUsername("superadmin@parkengage.com");
		login.enterPassword("Superadmin@1234");
	}

	@And("clicks on the login button")
	public void clicks_on_the_login_button()

	{
		login.clickLogin();
	}

	@Then("user should be redirected to the homepage")
	public void user_should_be_redirected_to_the_homepage() throws InterruptedException

	{

		login.verifyLogo();
		Thread.sleep(5000);
		driver.quit();
		  
	}

}
