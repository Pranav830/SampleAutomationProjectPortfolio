package uiTests;

import framework.base.BaseTest;
import framework.pages.HomePage;
import framework.pages.CartPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaceOrderTest extends BaseTest {

    @Test
    public void verifyPlaceOrderButton() throws InterruptedException {
        driver.findElement(By.cssSelector(".card-title a")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[text()='Add to cart']")).click();
        Thread.sleep(1000);
        driver.switchTo().alert().accept();

        HomePage home = new HomePage(driver);
        home.goToCart();

        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.isPlaceOrderVisible());
    }
}
