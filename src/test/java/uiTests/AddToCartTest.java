package uiTests;

import framework.base.BaseTest;
import framework.pages.HomePage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void addFirstProductToCart() throws InterruptedException {
        driver.findElement(By.cssSelector(".card-title a")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()='Add to cart']")).click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();

        HomePage home = new HomePage(driver);
        home.goToCart();

        Assert.assertTrue(driver.getTitle().toLowerCase().contains("cart"));
    }
}
