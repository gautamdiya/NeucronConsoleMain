package pages;

import static org.testng.Assert.assertTrue;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class MembersPage {
	private Page page;
    private Locator searchMembersField;
    private Locator addMemberButton;
    private Locator editButton;
    private Locator deleteButton;
    private Locator filter;
    private Locator emailAddressField;
    private Locator roleDropdown;
    private Locator businessModel;
    private Locator cancelButton;
    private Locator inviteMemberButton;
    private Locator currentRoleField;
    private Locator newRole;
    private Locator updateRoleButton;
    private Locator removeMemberButton;
   

    public MembersPage(Page page) {
        this.page = page;
        this.searchMembersField = page.locator("//input[@placeholder='Search Members']");
        this.addMemberButton= page.locator("//button[normalize-space()='Add Members']");
        this.editButton=page.locator("button:has(svg.lucide-pencil)");
        this.deleteButton = page.locator("button:has(svg.lucide-trash2)");
        this.filter=page.locator("//span[@class='text-black dark:text-white']");
        this.emailAddressField=page.locator("//input[@name='email']");
        this.roleDropdown=page.locator("//button[@role='combobox']");
        this.cancelButton=page.locator("//button[normalize-space()='Cancel']");
        this.inviteMemberButton=page.locator("//button[normalize-space()='Invite Member']");
        this.currentRoleField=page.locator("(//input[@data-component-path='src/components/dashboard/members/UpdateRoleDialog.tsx'])[1]");
        this.newRole=page.locator("//input[@placeholder='Enter new role']");
        this.updateRoleButton=page.locator("//button[normalize-space()='Update Role']");
        this.removeMemberButton=page.locator("//button[normalize-space()='Remove Member']");
    }
    public void addMember() throws InterruptedException {
    	page.locator("//span[normalize-space()='Members']").click();
    	page.waitForURL("**/members");
    	assertTrue((page.url().equals("http://localhost:8080/members")),"Not navigated to members page");
    	addMemberButton.click();
    	page.locator("//input[@name='email']").fill("gautamdiya25@gmail.com");
    	roleDropdown.click();
    	page.locator("div[role='option']:has-text('Administrator')").click();
    	inviteMemberButton.click();
    	page.reload();
    	if(page.locator("(//td)[2]").textContent().equalsIgnoreCase("Administrator")) {
    		System.out.println("New Member Added Successfully and Role is also Verified");
    	}else {
    		System.out.println("something is not right in the roles");
    	}
    	Locator cells = page.locator("//td");
    	System.out.println("Printing Data of New Member " );
    	for (int i = 0; i < 3; i++) {
    	    System.out.println(cells.nth(i).textContent());
    	}
    	
    	
    }
    public void searchMember() throws InterruptedException {
    	page.locator("//span[normalize-space()='Members']").click();
    	page.waitForURL("**/members");
    	assertTrue((page.url().equals("http://localhost:8080/members")),"Not navigated to members page");
    	searchMembersField.fill("Gautam");
    	Thread.sleep(2000);
    	Locator results=page.locator("//td[1]//div[@class='font-medium text-gray-900 dark:text-gray-100 flex items-center gap-2']");
    	String searchResults=results.textContent();
    	System.out.println(searchResults);
    	if(searchResults.contains("Gautam")) {
    		System.out.println("Search Memeber is Working Fine!!");
    	}
    }
    public void filterMembers() {
    	page.locator("//span[normalize-space()='Members']").click();
    	page.waitForURL("**/members");
    	assertTrue((page.url().equals("http://localhost:8080/members")),"Not navigated to members page");
    	filter.click();
    	page.locator("//div[normalize-space()='Administrator']").click();
    	if(page.locator("(//td)[2]").textContent().equalsIgnoreCase("Administrator")) {
    		System.out.println("New Member Added Successfully and Role is also Verified");
    	}
    }
    public void updateRole() {
    	page.locator("//span[normalize-space()='Members']").click();
    	page.waitForURL("**/members");
    	assertTrue((page.url().equals("http://localhost:8080/members")),"Not navigated to members page");
    	editButton.nth(0).click();
    	newRole.fill("Administrator");
    	updateRoleButton.click();
    	
    }
    public void deleteMember() {
    	page.locator("//span[normalize-space()='Members']").click();
    	page.waitForURL("**/members");
    	assertTrue((page.url().equals("http://localhost:8080/members")),"Not navigated to members page");
    	deleteButton.nth(0).click();
    	removeMemberButton.click();
    	page.reload();
    	Locator results=page.locator("(//td[1]//div[@class='font-medium text-gray-900 dark:text-gray-100 flex items-center gap-2'])[1]");
    	String searchResults=results.textContent();
    	System.out.println(searchResults);
    	if(!searchResults.contains("Gautam")) {
    		System.out.println("Search Memeber is Working Fine!!");
    	}
    }
}
