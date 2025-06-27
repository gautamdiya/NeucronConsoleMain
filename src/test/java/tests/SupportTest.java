package tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.SupportPage;

public class SupportTest extends BaseTest {
	@Test
	public void RaiseTicketTest() throws InterruptedException {
        page.navigate("http://localhost:8080/");
        LoginPage loginPage = new LoginPage(page);
	    loginPage.login("gautamdiya25@gmail.com", "RAJ.23renu");
        SupportPage supportpage = new SupportPage(page);
        supportpage.raiseTicket();
        page.waitForURL("**/support");
        assertTrue(page.url().contains("support"));
    }
	@Test
	public void previousTicketTest() {
		page.navigate("http://localhost:8080/");
        LoginPage loginPage = new LoginPage(page);
	    loginPage.login("gautamdiya25@gmail.com", "RAJ.23renu");
        SupportPage supportpage = new SupportPage(page);
        supportpage.previousTickets();
	}
}
