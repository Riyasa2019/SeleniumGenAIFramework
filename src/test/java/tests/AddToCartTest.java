package tests;
import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;
import utils.GenAIUtil;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void testAddToCart() {

        // Setup browser
        setup();

        try {
            // Step 1: Login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("standard_user", "secret_sauce");

            // Step 2: Product Page actions
            ProductPage productPage = new ProductPage(driver);

            // Get product name
            String productName = productPage.getProductName();
            System.out.println("Product Name: " + productName);

            // Add to cart
            productPage.addToCart();
            productPage.goToCart();

            // Step 3: GenAI Validation 🔥
            String aiResult = GenAIUtil.validateProduct(productName);
            System.out.println("AI Result: " + aiResult);

            if (aiResult.equalsIgnoreCase("YES")) {
                System.out.println("✅ AI Validation Passed");
            } else {
                System.out.println("❌ AI Validation Failed");
              
            }

        } catch (Exception e) {

            System.out.println("❌ Exception: " + e.getMessage());
        }

        // Close browser
        tearDown();
    }
}
