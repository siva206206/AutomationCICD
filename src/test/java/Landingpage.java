import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landingpage extends Abstractcomponent {

    WebDriver driver;

    public Landingpage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }
    //Initializing Webelements using PageFactory.
    @FindBy(id="userEmail")
    WebElement userName;

    @FindBy(id="userPassword")
    WebElement passWord;

    @FindBy(id="login")
    WebElement login;

    @FindBy(css="[class*='flyInOut']")
    WebElement errorMessage;

    public ProductCatalog loginToApp(String email, String password)
    {
        userName.sendKeys(email);
        passWord.sendKeys(password);
        login.click();

        ProductCatalog productCatalog=new ProductCatalog(driver);
        return productCatalog;
    }

    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client");
    }

    public String getErrorMessage()
    {
       waitForWebelementToAppear(errorMessage);
       errorMessage.getText();
       return errorMessage.getText();
    }

}
