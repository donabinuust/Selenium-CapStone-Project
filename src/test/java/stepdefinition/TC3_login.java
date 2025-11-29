package stepdefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageobjects.LoginPage;

public class TC3_login {
	
	LoginPage loginPage = new LoginPage(hooks.driver);

	@Given("user is in the login page")
	public void user_is_in_the_login_page() {
	    loginPage.openLoginPage();
	}
	
	@When("user enters {string} and {string}")
	public void user_enters_and(String email, String password) {
	    loginPage.enterEmail(email);
	    loginPage.enterPassword(password);
	    loginPage.clickLogin();
	}
}
