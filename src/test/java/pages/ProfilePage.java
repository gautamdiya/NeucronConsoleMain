package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

import utils.PhoneNumberUtil;
import utils.TestDataStore;

public class ProfilePage {
	private Page page;
	private Locator profileDeleteButton;
    private Locator nameField;
    private Locator userNameField;
    private Locator emailField;
    private Locator phoneField;
    private Locator selectCurrencyDropdown;
    private Locator regionDropdown;
    private Locator languageDropdown;
    private Locator secondaryCurrencyDropdown;
    private Locator switchButton;
    private Locator editButton;
    private Locator saveButton;
    private Locator panNumberField;
    private Locator businessNameField;
    private Locator businessTypeRadioButton;
    private Locator businessmodelRadioButton;
    private Locator businessCategoryDropdown;
    private Locator businessSubCategoryDropdown;
    private Locator businessDescriptionField;
    private Locator purposeField;
    private Locator cinNumberField;
    private Locator gstinNumberField;
    private Locator businessAddressField;
    private Locator cityField;
    private Locator pinCodeField;
    private Locator countryDropdown;
    private Locator businessWeb;
    private Locator appStoreLink;
    private Locator cancelButton;
    private Locator updateButton;

    public ProfilePage(Page page) {
        this.page = page;
        this.profileDeleteButton=page.locator("svg.lucide-trash");
        this.nameField=page.locator("(//input)[2]");
        this.userNameField=page.locator("(//input)[3]");
        this.emailField=page.locator("(//input)[4]");
        this.phoneField=page.locator("(//input)[5]");
        this.selectCurrencyDropdown=page.locator("(//button[@role='combobox'])[1]");
        this.regionDropdown=page.locator("(//button[@role='combobox'])[2]");
        this.languageDropdown=page.locator("(//button[@role='combobox'])[3]");
        this.secondaryCurrencyDropdown=page.locator("(//button[@role='combobox'])[4]");
        this.switchButton=page.locator("//button[@role='switch']");
        this.editButton=page.locator("svg.lucide-pencil.cursor-pointer");
        this.saveButton=page.locator("//button[normalize-space()='Save']");
        this.panNumberField=page.locator("//input[@placeholder='Enter your business PAN number']");
        this.businessNameField=page.locator("//input[@placeholder='Enter your business name']");
        this.businessTypeRadioButton=page.locator("//input[@id='publicType']");
        this.businessmodelRadioButton=page.locator("//input[@id='b2cModel']");
        this.businessCategoryDropdown=page.locator("//select[@name='business_category']");
        this.businessSubCategoryDropdown=page.locator("//select[@name='business_sub_category']");
        this.businessDescriptionField=page.locator("(//textarea[@placeholder='Type Here...'])[1]");
        this.purposeField=page.locator("(//textarea[@placeholder='Type Here...'])[2]");
        this.cinNumberField=page.locator("//input[@placeholder='Enter CIN number']");
        this.gstinNumberField=page.locator("//input[@placeholder='Enter GSTIN number']");
        this.businessAddressField=page.locator("//input[@placeholder='Enter your business address']");
        this.cityField=page.locator("//input[@placeholder='Enter city']");
        this.pinCodeField=page.locator("//input[@placeholder='Enter pin code']");
        this.countryDropdown=page.locator("//input[@placeholder='Select country']");
        this.businessWeb=page.locator("//input[@placeholder='Enter website URL']");
        this.appStoreLink=page.locator("//input[@placeholder='Enter link to app']");
        this.cancelButton=page.locator("//button[normalize-space()='Cancel']");
        this.updateButton=page.locator("//button[normalize-space()='Update']");
    }
    public void profileSetUp(String tempEmail,String phoneNumber) {
    	page.locator("//span[normalize-space()='Profile']").click();
    		editButton.nth(0).click();
    		nameField.click();
    		nameField.fill("TestingName");
    		saveButton.nth(0).click();
    	if(userNameField.isDisabled()) {
    		editButton.nth(1).click();
    		userNameField.click();
    		userNameField.fill("TestingUserName");
    		saveButton.nth(0).click();
    		System.out.println("Username");
    	}
    	if(emailField.isDisabled()) {
    		editButton.nth(2).click();
    		page.locator("//input[@placeholder='Enter Email Address']").fill(tempEmail);
    		page.locator("//input[@placeholder='Confirm Email Address']").fill(tempEmail);
    		page.locator("//button[normalize-space()='Verify']").click();
    		System.out.println("email");
    	}
    	if(phoneField.isDisabled()) {
    		editButton.nth(3).click();
    		Locator newPhoneNumber=page.locator("//input[@placeholder='New Phone Number']");
    		newPhoneNumber.fill(phoneNumber);
    		page.locator("//button[normalize-space()='Update']").click();
    		saveButton.click();
    	}
    	 regionDropdown.click();
         page.locator("div[role='option']:has-text('India'), li[role='option']:has-text('India')").first().click();
         selectCurrencyDropdown.click();
         page.locator("div[role='option']:has-text('INR'), li[role='option']:has-text('INR')").first().click();
         languageDropdown.click();
         page.locator("div[role='option']:has-text('English'), li[role='option']:has-text('English')").first().click();
    	saveButton.click();
    }
    public void kybDetails() {
    	page.locator("//button[contains(text(),'KYB ')]").click();
    	panNumberField.fill("1234567891");
    	businessNameField.fill("Automation Test");
    	businessTypeRadioButton.click();
    	businessmodelRadioButton.click();
    	businessCategoryDropdown.click();
    	page.selectOption("select[name='business_category']", 
    		    new SelectOption().setLabel("Technology"));
    	businessSubCategoryDropdown.click();
    	businessSubCategoryDropdown.selectOption("software");
//    	page.keyboard().press("Tab");
    	businessDescriptionField.click();
    	businessDescriptionField.fill("HI This is automation Test");
    	purposeField.fill("Automation Testing");
    	cinNumberField.fill("123456789123456789123");
    	gstinNumberField.fill("123456789123456");
    	businessAddressField.fill("123 Street");
    	cityField.fill("New Delhi");
    	pinCodeField.fill("110012");
    	countryDropdown.click();
    	page.locator("//div[@class='flex items-center px-4 py-2 hover:bg-gray-100 dark:hover:bg-gray-700 cursor-pointer '][.//img[@alt='India'] and .//span[text()='India']]").click();
    	businessWeb.fill("www.google.com");
    	appStoreLink.fill("www.google.com");
    	updateButton.click();
    }
}
