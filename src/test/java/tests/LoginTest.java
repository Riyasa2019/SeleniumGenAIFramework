package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import utils.ScreenshotUtil;

public class LoginTest extends BaseTest {

    @Test
    public void testLogin() {

        // Setup browser
        setup();

        try {
            // Create Login Page object
            LoginPage loginPage = new LoginPage(driver);

            // Perform login
            loginPage.login("standard_user", "secret_sauce");

            // Validation
            if (driver.getCurrentUrl().contains("inventory")) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Login Failed");

                // Take screenshot on failure
                
            }

        } catch (Exception e) {

            // Capture screenshot if any exception
            
            System.out.println("❌ Exception occurred: " + e.getMessage());
        }

        // Close browser
        tearDown();
    }
}
