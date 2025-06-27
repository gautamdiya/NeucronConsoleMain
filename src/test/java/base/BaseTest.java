package base;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import pages.LoginPage;

public class BaseTest {
	    protected static Playwright playwright;
	    protected static Browser browser;
	    protected static BrowserContext context;
	    protected static Page page;

	    @BeforeClass
	    public void setup() {
	        playwright = Playwright.create();
	        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	        context = browser.newContext();
	        page = context.newPage();
	    }

	    @AfterClass
	    public void tearDown() {
	        browser.close();
	        playwright.close();
	    }

}
