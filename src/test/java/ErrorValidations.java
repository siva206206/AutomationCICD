import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ErrorValidations extends BaseTest {

    @Test (groups = "ErrorHandling")
    public void loginErrorValidation()
    {
        String userName="asmaaa@example.com";
        String passWord="Test@12345";

        landingpage.loginToApp(userName,passWord);
        Assert.assertEquals("Incorrect email or password.",landingpage.getErrorMessage());
    }

    @Test
    public void productErrorValidation()
    {

        String userName="asma@example.com";
        String passWord="Test@12345";
        String productName="ZARA COAT 3";

        ProductCatalog productCatalog= landingpage.loginToApp(userName,passWord);

        List<WebElement> products=productCatalog.getProductsList();
        productCatalog.addProductToCart(productName);
        Cartpage cartpage=productCatalog.goToCartPage();
        Boolean match=cartpage.verifyProductDisplay(productName);
        Assert.assertTrue(match);

    }
}
