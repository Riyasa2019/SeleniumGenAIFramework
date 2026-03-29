package utils;

public class GenAIUtil {

    public static String validateProduct(String productName) {

        // Mock AI logic
        if (productName.toLowerCase().contains("sauce")) {
            return "YES";
        } else {
            return "NO";
        }
    }
}
