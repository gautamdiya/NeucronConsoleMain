package pages;

import static org.testng.Assert.assertTrue;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;

public class WalletPage {
	private Page page;
    private Locator region;
    private Locator currency;
    private Locator language;
    private Locator saveButton;
    private Locator panNumber;
    private Locator businessName;
    private Locator businessType;
    private Locator businessModel;
    private Locator businessCategory;
    private Locator businessSubCategory;
    private Locator businessDescription;
    private Locator purpose;
    private Locator cinNumber;
    private Locator gstinNumber;
    private Locator businessAddress;
    private Locator city;
    private Locator pinCode;
    private Locator country;
    private Locator businessWeb;
    private Locator appStoreLink;
    private Locator submitButton;
    private Locator createAssetButton;
    private Locator assetTypeDropdown;
    private Locator assetName;
    private Locator assetAmount;
    private Locator assetIssueOrg;
    private Locator assetRegion;
    private Locator assetStartTime;
    private Locator assetVenue;
    private Locator assetTimezone;
    private Locator assetSubmitButton;
    private Locator send;
    private Locator receive;
    private Locator paymail;

    public WalletPage(Page page) {
        this.page = page;
        this.region = page.locator("(//button[@role='combobox'])[1]");
        this.currency = page.locator("(//button[@role='combobox'])[2]");
        this.language=page.locator("(//button[@role='combobox'])[3]");
        this.saveButton = page.locator("//button[normalize-space()='Save']");
        this.panNumber=page.locator("//input[@placeholder='Enter your business PAN number']");
        this.businessName=page.locator("//input[@placeholder='Enter your business name']");
        this.businessType=page.locator("//input[@id='publicType']");
        this.businessModel=page.locator("//input[@id='b2cModel']");
        this.businessCategory=page.locator("//select[@name='business_category']");
        this.businessSubCategory=page.locator("//select[@name='business_sub_category']");
        this.businessDescription=page.locator("(//textarea[@placeholder='Type Here...'])[1]");
        this.purpose=page.locator("(//textarea[@placeholder='Type Here...'])[2]");
        this.cinNumber=page.locator("//input[@placeholder='Enter CIN number']");
        this.gstinNumber=page.locator("//input[@placeholder='Enter GSTIN number']");
        this.businessAddress=page.locator("//input[@placeholder='Enter your business address']");
        this.city=page.locator("//input[@placeholder='Enter city']");
        this.pinCode=page.locator("//input[@placeholder='Enter pin code']");
        this.country=page.locator("//input[@placeholder='Select country']");
        this.businessWeb=page.locator("//input[@placeholder='Enter website URL']");
        this.appStoreLink=page.locator("//input[@placeholder='Enter link to app']");
        this.submitButton=page.locator("//button[normalize-space()='Submit']");
        this.createAssetButton=page.locator("//button[normalize-space()='Create Asset']");
        this.assetTypeDropdown=page.locator("//select[@name='asset_type']");
      this.assetName=page.locator("//input[@placeholder='Enter asset name']");
      this.assetAmount=page.locator("//input[@placeholder='Enter amount']");
      this.assetIssueOrg=page.locator("//input[@placeholder='Enter Issue Organization']");
      this.assetRegion=page.locator("//input[@placeholder='Enter The Region']");
      this.assetStartTime=page.locator("//input[@name='starttime']");
      this.assetVenue=page.locator("//input[@placeholder='Enter The Venue']");
      this.assetTimezone=page.locator("//select[@name='timezone']");
      this.assetSubmitButton=page.locator("//button[@type='submit']");
      this.send=page.locator("//button[normalize-space()='Send']");
      this.receive=page.locator("//button[normalize-space()='Receive']");
      this.paymail=page.locator("//input[@placeholder='Enter Paymail(e.g., user@neucron.io)']");
    }

    public void profileSetUp() {
        region.click();
        page.locator("div[role='option']:has-text('India'), li[role='option']:has-text('India')").first().click();
        currency.click();
        page.locator("div[role='option']:has-text('INR'), li[role='option']:has-text('INR')").first().click();
        language.click();
        page.locator("div[role='option']:has-text('English'), li[role='option']:has-text('English')").first().click();
        saveButton.click();
}
    public void KYBModuleSetup() {
    	page.locator("//button[contains(text(),'KYB Module')]").click();
    	panNumber.fill("1234567891");
    	businessName.fill("Automation Test");
    	businessType.click();
    	businessModel.click();
    	businessCategory.click();
    	page.selectOption("select[name='business_category']", 
    		    new SelectOption().setLabel("Technology"));
    	businessSubCategory.click();
    	businessSubCategory.selectOption("software");
//    	page.keyboard().press("Tab");
    	businessDescription.click();
    	businessDescription.fill("HI This is automation Test");
    	purpose.fill("Automation Testing");
    	cinNumber.fill("123456789123456789123");
    	gstinNumber.fill("123456789123456");
    	businessAddress.fill("123 Street");
    	city.fill("New Delhi");
    	pinCode.fill("110012");
    	country.click();
    	page.locator("(//div[@data-lov-id='src/components/onboarding/KybModuleForm.tsx:688:30'])[111]").first().click();
    	businessWeb.fill("https://chromewebstore.google.com/");
    	appStoreLink.fill("https://chromewebstore.google.com/");
    	submitButton.click();
    }
    public void createAsset() throws InterruptedException {
        createAssetButton.click();
        page.waitForSelector("//h2[contains(text(), 'Create New Asset')]");
    	assetTypeDropdown.selectOption("Stas");
        assetName.fill("TestAssetName");
        assetAmount.fill("1000");
        assetIssueOrg.fill("TestOrg");
        assetRegion.fill("TestRegion");
        page.keyboard().press("Tab");
//        assetStartTime.click();
//        assetStartTime.fill("31080020241730");
        page.waitForTimeout(500); // 0.5 seconds
     page.keyboard().type("31080020241730"); 
        assetVenue.fill("TestVenue");
        assetTimezone.selectOption("Asia");
        assetSubmitButton.click();
        Locator toastTitle = page.locator("//div[contains(text(), 'Asset Created')]");
        toastTitle.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));

        // Optionally verify the description as well
        Locator toastDesc = page.locator("//div[contains(text(), 'Your asset has been created and minted successfully.')]");
        assertTrue(toastDesc.isVisible(), "Toast description not visible or incorrect.");
        page.reload();
        String assetTitle=page.locator("//h1[@data-lov-name='h1']").textContent();
        System.out.println(assetTitle);
    }
    public void sendAsset() {
    	page.locator("//h1[@data-lov-name='h1']").click();
    	send.click();
    	paymail.fill("");
    }
    public void receive() {
    	
    }
}
