package tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;

import base.BaseTest;
import pages.LoginPage;
import pages.MembersPage;
import pages.ProfilePage;
import pages.WalletPage;
import utils.TestDataStore;
public class MemberTest extends BaseTest{
	@Test(priority=1)
	public void addMemberTest() throws InterruptedException {
		page.navigate("http://localhost:8080/");
		//String email = TestDataStore.latestEmail;
        //String password = TestDataStore.latestPassword;
		LoginPage loginPage = new LoginPage(page);
		loginPage.login("gautamdiya25@gmail.com", "RAJ.23renu");
	    //loginPage.login(email, password);
        MembersPage memberpage = new MembersPage(page);
        memberpage.addMember();
       
        
    }
	@Test
	public void searchMemberTest() throws InterruptedException {
		page.navigate("http://localhost:8080/");
		//String email = TestDataStore.latestEmail;
        //String password = TestDataStore.latestPassword;
		LoginPage loginPage = new LoginPage(page);
		loginPage.login("gautamdiya25@gmail.com", "RAJ.23renu");
	    //loginPage.login(email, password);
        MembersPage memberpage = new MembersPage(page);
        memberpage.searchMember();
	}
	@Test
	public void deleteMemberTest() {
		page.navigate("http://localhost:8080/");
		//String email = TestDataStore.latestEmail;
        //String password = TestDataStore.latestPassword;
		LoginPage loginPage = new LoginPage(page);
		loginPage.login("gautamdiya25@gmail.com", "RAJ.23renu");
	    //loginPage.login(email, password);
        MembersPage memberpage = new MembersPage(page);
        memberpage.deleteMember();
	}
	@Test
	public void updateRoleTest() {
		page.navigate("http://localhost:8080/");
		LoginPage loginPage = new LoginPage(page);
		loginPage.login("gautamdiya25@gmail.com", "RAJ.23renu");
	    //loginPage.login(email, password);
        MembersPage memberpage = new MembersPage(page);
        memberpage.updateRole();
	}
	@Test
	public void filterMemberTest() {
		page.navigate("http://localhost:8080/");
		LoginPage loginPage = new LoginPage(page);
		loginPage.login("gautamdiya25@gmail.com", "RAJ.23renu");
		MembersPage memberpage = new MembersPage(page);
        memberpage.filterMembers();
	}
}
