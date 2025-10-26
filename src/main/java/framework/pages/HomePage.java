package framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;

    private By loginBtn = By.id("login2");
    private By signupBtn = By.id("signin2");
    private By cartLink = By.id("cartur");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public void goToCart() {
        driver.findElement(cartLink).click();
    }
}
