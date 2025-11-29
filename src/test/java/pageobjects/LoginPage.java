package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    private By homePage = By.linkText("home");
    private By loginPage = By.linkText("Login");
    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By loginButton = By.className("btn-primary");

    public void openLoginPage() {
        driver.findElement(homePage).click();
        driver.findElement(loginPage).click();
    }
    
    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
}