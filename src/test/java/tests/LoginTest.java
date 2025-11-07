package tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.TestDataStore;

public class LoginTest extends BaseTest {
  
    @Test
    public void ValidLoginTest() throws InterruptedException {
    	page.navigate("https://www.neucron.io");
        LoginPage loginPage = new LoginPage(page);

        // Use credentials from SignUp test
        String email = TestDataStore.latestEmail;
        String password = TestDataStore.latestPassword;

        System.out.println("Logging in with: " + email);
        loginPage.login(email, password);

        page.waitForURL("**/wallet");
        assertTrue(page.url().contains("wallet"));
    }
}  
        