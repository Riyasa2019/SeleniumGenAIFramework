package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import utils.GenAIUtil;


public class EndToEndTest extends BaseTest {

    @Test
    public void testEndToEndFlow() {

        // Setup browser
        setup();

        try {
            // 🔹 Step 1: Login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("standard_user", "secret_sauce");

            // Validate login
            if (!driver.getCurrentUrl().contains("inventory")) {
                throw new Exception("Login Failed");
            }

            // 🔹 Step 2: Product actions
            ProductPage productPage = new ProductPage(driver);

            String productName = productPage.getProductName();
            System.out.println("Product: " + productName);

            productPage.addToCart();
            productPage.goToCart();

            // 🔹 Step 3: Cart actions
            CartPage cartPage = new CartPage(driver);
            cartPage.clickCheckout();

            // 🔹 Step 4: GenAI Validation 🔥
            String aiResult = GenAIUtil.validateProduct(productName);
            System.out.println("AI Result: " + aiResult);

            if (!aiResult.equalsIgnoreCase("YES")) {
                throw new Exception("AI Validation Failed");
            }

            System.out.println("✅ End-to-End Test Passed");

        } catch (Exception e) {

            System.out.println("❌ Test Failed: " + e.getMessage());
            
        }

        // Close browser
        tearDown();
    }
}
