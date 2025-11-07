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
		String email = TestDataStore.latestEmail;
        String password = TestDataStore.latestPassword;
        LoginPage loginPage = new LoginPage(page);
	    loginPage.login(email, password);
        MembersPage memberpage = new MembersPage(page);
        memberpage.addMember();
       
        
    }
	@Test(priority=2)
	public void searchMemberTest() throws InterruptedException {
        MembersPage memberpage = new MembersPage(page);
        memberpage.searchMember();
	}
	@Test(priority=5)
	public void deleteMemberTest() {
        MembersPage memberpage = new MembersPage(page);
        memberpage.deleteMember();
	}
	@Test(priority=3)
	public void updateRoleTest() {
        MembersPage memberpage = new MembersPage(page);
        memberpage.updateRole();
	}
	@Test(priority=4)
	public void filterMemberTest() {
		MembersPage memberpage = new MembersPage(page);
        memberpage.filterMembers();
	}
}
