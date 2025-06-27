package tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;

import base.BaseTest;
import pages.LoginPage;
import pages.ProfilePage;
import pages.WalletPage;
import utils.TestDataStore;
public class ProfileTest extends BaseTest{
	@Test(priority=1)
	public void SetupTest() throws InterruptedException {
		page.navigate("http://localhost:8080/");
		String email = "automationtesttimechains@gmail.com";
        String password = "RAJ.23renu";
		LoginPage loginPage = new LoginPage(page);
	    loginPage.login(email, password);
        ProfilePage profilepage = new ProfilePage(page);
        profilepage.profileSetUp();
    }
	
	@Test(priority=2)
	public void KYBDetailsTest() {
		page.navigate("http://localhost:8080/");
		String email = "automationtesttimechains@gmail.com";
        String password = "RAJ.23renu";
		LoginPage loginPage = new LoginPage(page);
	    loginPage.login(email, password);
	    ProfilePage profilepage = new ProfilePage(page);
        profilepage.kybDetails();
	}
}
