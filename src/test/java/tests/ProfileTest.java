package tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;

import base.BaseTest;
import pages.LoginPage;
import pages.ProfilePage;
import pages.WalletPage;
import utils.PhoneNumberUtil;
import utils.TempMailsUtils;
import utils.TestDataStore;
public class ProfileTest extends BaseTest{
	@Test(priority=1)
	public void SetupTest() throws InterruptedException {
		String tempEmail = TempMailsUtils.generateRandomEmail();
		String phoneNumber = PhoneNumberUtil.generateRandomPhoneNumber();
		page.navigate("http://localhost:8080/");
		String email = TestDataStore.latestEmail;
        String password = TestDataStore.latestPassword;
		LoginPage loginPage = new LoginPage(page);
	    loginPage.login(email, password);
        ProfilePage profilepage = new ProfilePage(page);
        profilepage.profileSetUp(tempEmail,phoneNumber);
    }
	
	@Test(priority=2)
	public void KYBDetailsTest() {
	    ProfilePage profilepage = new ProfilePage(page);
        profilepage.kybDetails();
	}
}
