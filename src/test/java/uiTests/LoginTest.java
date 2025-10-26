package uiTests;

import framework.base.BaseTest;
import framework.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginModalOpens() {
        HomePage home = new HomePage(driver);
        home.clickLogin();
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("store"));
    }
}
