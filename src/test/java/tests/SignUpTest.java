package tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.microsoft.playwright.Page;

import base.BaseTest;
import utils.TempMailsUtils;
import utils.TestDataStore;
import pages.LoginPage;
import pages.SignUpPage;

public class SignUpTest extends BaseTest {

    @Test
    public void ValidSignUpWithTempEmailTest() throws Exception {
        String tempEmail = TempMailsUtils.generateRandomEmail();
        String password = "Test@123";

        page.navigate("http://localhost:8080/");
        SignUpPage signUpPage = new SignUpPage(page);
        signUpPage.signUp(tempEmail, password);
        TestDataStore.latestEmail = tempEmail;
        TestDataStore.latestPassword = password;
        
        Page originalPage = page;

        Page popup = originalPage.waitForPopup(() -> {
            // The action that opens the new tab
            page.locator("//button[normalize-space()='Verify Email']").click();
        });

        // ✅ Step 2: Wait for the new tab to load
        popup.waitForLoadState();

        // ✅ Step 3: Print its URL (optional)
        System.out.println("New tab opened: " + popup.url());

        // ✅ Step 4: Close the popup
        popup.close();

        // ✅ Step 5: Switch back to original tab
        originalPage.bringToFront();
        page.navigate("http://localhost:8080/login");
        assertTrue(page.url().contains("wallet"));
        // Wait for the verification email
//        var emails = TempMailsUtils.getMessages(tempEmail);
//        int messageId = emails.getJSONObject(0).getInt("id");
//
//        String verificationLink = TempMailsUtils.extractVerificationLink(tempEmail, messageId);
//
//        // Go to the link
//        page.navigate(verificationLink);
//
//        // Now assert you're logged in
//        page.navigate("http://localhost:8080/login");
//        assertTrue(page.url().contains("wallet"));
  
    }
}
