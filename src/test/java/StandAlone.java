


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

/*public class StandAlone {


   public WebDriver driver;
 //   Loginpage loginpage=new Loginpage();
 // ProductCatalog productCatalog=new ProductCatalog(driver);
String userName="asma@example.com";
String passWord="Test@12345";
String productName="ZARA COAT 3";

/*public WebDriver initializeDriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream input= new FileInputStream(System.getProperty("user.dir")+"/src/test/java/GlobalData.properties");
        prop.load(input);
        String browserName=   prop.getProperty("browser"); //get browser from properties file and store in a string
    if (browserName.equalsIgnoreCase("chrome"))
    {
         driver= new ChromeDriver();
    }
    else if (browserName.equalsIgnoreCase("firefox")) {
         driver= new FirefoxDriver();
    }
    else
    {
         driver=new EdgeDriver();
    }
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    driver.manage().window().maximize();
    return driver;
}

 /*   public void goToLogin(){
        driver.get("https://rahulshettyacademy.com/client");
    }*/

 /*   public void loginToApp(){
        driver.findElement(By.id("userEmail")).sendKeys(userName);
        driver.findElement(By.id("userPassword")).sendKeys(passWord);
        driver.findElement(By.id("login")).click();
    } */

 /*   public void implicitWait()
    {

    }

    public void goToProducts() throws InterruptedException {

        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(7));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
        List<WebElement> productsList= driver.findElements(By.cssSelector(".mb-3"));



        WebElement  prod  =  productsList.stream().filter(product
                -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
        prod.findElement(By.xpath("(//button[@class='btn w-10 rounded'])")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ng-animating")));
        WebElement clicker=  driver.findElement(By.cssSelector("[routerlink*='cart']"));
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        clicker.click();

    }
//".cartSection h3")

    public void goToCartPage() throws InterruptedException {

        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(5));

        //List the cart Products
        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
        Boolean matchedProduct = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));

        Assert.assertTrue(matchedProduct);

        driver.findElement(By.cssSelector(".totalRow button")).click();



    }

    public void placeOrder()
    {

        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(5));
        Actions actionDriver = new Actions(driver);
        actionDriver.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

        driver.findElement(By.xpath("(//button[contains(@class, 'ta-item')])[2]")).click();
        driver.findElement(By.xpath("//a[@class='btnn action__submit ng-star-inserted']")).click();

        String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
    }

}


*/