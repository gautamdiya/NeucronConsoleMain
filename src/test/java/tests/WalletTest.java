package tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;

import base.BaseTest;
import pages.LoginPage;
import pages.WalletPage;
import utils.TestDataStore;
public class WalletTest extends BaseTest{
	@Test(priority=1)
	public void SetupTest() throws InterruptedException {
		page.navigate("http://localhost:8080/");
		String email = "automationtesttimechains@gmail.com";
        String password = "RAJ.23renu";
		LoginPage loginPage = new LoginPage(page);
	    loginPage.login(email, password);
        WalletPage walletpage = new WalletPage(page);
        walletpage.profileSetUp();
        page.waitForURL("**/wallet");
    }
	
	@Test(priority=2)
	public void KYBModuleTest() {
		String email = "gautamdiya25@gmail.com";
        String password = "RAJ.23renu";
	    WalletPage walletpage = new WalletPage(page);
	    walletpage.KYBModuleSetup();
	}

	@Test(priority=3)
	public void createAssetTest() throws InterruptedException{
		page.navigate("http://localhost:8080");
		String email = "automationtesttimechains@gmail.com";
        String password = "RAJ.23renu";
		LoginPage loginPage = new LoginPage(page);
	    loginPage.login(email, password);
        WalletPage walletpage = new WalletPage(page);
        walletpage.createAsset();
	}
}
