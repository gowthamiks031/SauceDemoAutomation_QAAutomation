package testCases;

import testBase.BaseTest;
import pageObjects.InventoryPage;
import pageObjects.LoginPage;
import utilities.TestListener;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {

        TestListener.test.info("Launching application");

        LoginPage login = new LoginPage(driver);

        TestListener.test.info("Entering credentials");

        login.login("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(driver);

        TestListener.test.info("Validating inventory page");

        Assert.assertTrue(
                inventory.isDashboardDisplayed(),
                "Inventory dashboard not displayed after login");
    }
    
}