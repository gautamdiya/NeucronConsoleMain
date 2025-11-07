package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class SupportPage {
	private Page page;
    private Locator fullName;
    private Locator email;
    private Locator subject;
    private Locator priority; 
    private Locator concernField;
    private Locator attachment;
    private Locator submitTicketButton; 
    private Locator cancelButton;
    private Locator previousTicketsButton;
    private Locator searchAssetsField;
      

    public SupportPage(Page page) {
        this.page = page; 
        this.fullName=page.locator("//input[@placeholder='Enter Your Full Name']");
        this.email = page.locator("//input[@placeholder='Enter Email Address']");
        this.subject = page.locator("//input[@placeholder='Enter Ticket Subject']");
        this.priority = page.locator("//button[@role='combobox']");
        this.concernField=page.locator("//textarea[@placeholder='Describe your issue in detail']");
        this.attachment=page.locator("(//div[@data-component-file='input.tsx'])[5]");
        this.cancelButton=page.locator("//button[normalize-space()='Cancel']");
        this.submitTicketButton=page.locator("//button[normalize-space()='Submit Ticket']");
    }

    public void raiseTicket() {
    	page.locator("//span[normalize-space()='Support']").click();
    	fullName.fill("Automation");
    	email.fill("automationtesttimechains@gmail.com");
    	subject.fill("Testing");
    	priority.click();
    	Locator desiredOption = page.locator("div[role='option']:has-text('Medium'), li[role='option']:has-text('Medium')");
    	desiredOption.click();
    	concernField.click();
    	concernField.fill("This is automation test for rasing a ticket");
    	submitTicketButton.click();
}
    public void previousTickets() {
    	page.locator("//span[normalize-space()='Support']").click();
    	page.locator("//button[normalize-space()='Previous Tickets']").click();
    	for (int i = 1; i < 5; i++) {
    	    System.out.println(page.locator("//tr[1]//td[" + i + "]").textContent());
    	}
    }
}
