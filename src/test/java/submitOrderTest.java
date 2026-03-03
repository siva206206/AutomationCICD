import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class submitOrderTest extends BaseTest {

@Test(dataProvider="getData")
        public void submitOrder(HashMap<String,String> input) throws IOException {

        ProductCatalog productCatalog= landingpage.loginToApp(input.get("userEmail"),input.get("userPassword"));

        List<WebElement> products=productCatalog.getProductsList();
        productCatalog.addProductToCart(input.get("userProduct"));
        Cartpage cartpage=productCatalog.goToCartPage();
        Boolean match=cartpage.verifyProductDisplay(input.get("userProduct"));
        Assert.assertTrue(match);

        Checkoutpage checkoutpage=cartpage.goToCheckOut();
        checkoutpage.selectCountry("india");
        Confirmationpage confirmationpage= checkoutpage.submitOrder();

        String confirmMessage=  confirmationpage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
 }

 @Test(dataProvider="getData" , dependsOnMethods = {"submitOrder"})
        public void orderHistoryTest(HashMap<String,String> input1) throws IOException
 {
         ProductCatalog productCatalog= landingpage.loginToApp(input1.get("userEmail"),input1.get("userPassword"));
         OrderPage orderPage=productCatalog.goToOrderPage();
        String productRetrieved= String.valueOf(orderPage.verifyOrderDisplay(input1.get("userProduct")));
        Assert.assertTrue(Boolean.parseBoolean(productRetrieved));
 }

 @DataProvider
    public Object[][] getData() throws IOException {
     List<HashMap<String, String>> data= getJsondataToMap(System.getProperty("user.dir") + "/src/test/java/PurchaseOrder.json");
   //  return new Object[][] {{data.get(0)}};
          return new Object[][] {{data.get(0)},{data.get(1)}};
 }

 public String getScreenShot(String testCaseName) throws IOException {
     TakesScreenshot ts=(TakesScreenshot) driver;
     File source= ts.getScreenshotAs(OutputType.FILE);
     File file=new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
     FileUtils.copyFile(source,file);
     return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
 }
}

//Completed till Section 21 and started with interview questions.
