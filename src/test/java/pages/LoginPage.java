package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {
	    private Page page;
	    private Locator loginPageButton;
	    private Locator usernameInput;
	    private Locator passwordInput;
	    private Locator loginButton;

	    public LoginPage(Page page) {
	        this.page = page;
	        this.loginPageButton=page.locator("//a[normalize-space()='Log In']");
	        this.usernameInput = page.locator("//input[@placeholder='name@example.com']");
	        this.passwordInput = page.locator("//input[@placeholder='••••••••']");
	        this.loginButton = page.locator("//button[normalize-space()='Sign In']");
	    }

	    public void login(String user, String pass) {
	    	loginPageButton.click();
	        usernameInput.fill(user);
	        passwordInput.fill(pass);
	        loginButton.click();
	}

}
