package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class SignUpPage {
	private Page page;
    private Locator emailInput;
    private Locator passwordInput;
    private Locator acceptTerms;
    private Locator signUpButton;

    public SignUpPage(Page page) {
        this.page = page;
        this.emailInput = page.locator("//input[@placeholder='name@example.com']");
        this.passwordInput = page.locator("//input[@placeholder='••••••••']");
        this.acceptTerms=page.locator("//button[@id='acceptTerms']");
        this.signUpButton = page.locator("//button[normalize-space()='Sign Up']");
    }

    public void signUp(String user, String pass) {
        emailInput.fill(user);
        passwordInput.fill(pass);
        acceptTerms.click();
        signUpButton.click();
}
}
