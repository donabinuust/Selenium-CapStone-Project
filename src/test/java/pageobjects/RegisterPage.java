package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    private By homePage = By.linkText("home");
    private By registerPage = By.linkText("Register");
    private By nameField = By.id("name");
    private By companyField = By.id("company");
    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By confirmPasswordField = By.id("password-confirm");
    private By registerButton = By.className("btn-primary");

    public void openRegisterPage() {
        driver.findElement(homePage).click();
        driver.findElement(registerPage).click();
    }
    
    public void enterName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }
    
    public void enterCompany(String company) {
        driver.findElement(companyField).sendKeys(company);
    }
    
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }
    
    public void enterConfirmPassword(String confirmPassword) {
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
    }

    public void clickRegister() {
        driver.findElement(registerButton).click();
    }
}