import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Checkoutpage extends Abstractcomponent {

    WebDriver driver;

    public Checkoutpage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);

    }

    @FindBy(css = "[placeholder='Select Country']")
    WebElement country;

    @FindBy(xpath = "(//button[contains(@class, 'ta-item')])[2]")
    WebElement selectCountry;

    @FindBy(xpath = "//a[@class='btnn action__submit ng-star-inserted']")
    WebElement submit;

    By results= By.cssSelector(".ta-results");

    public void selectCountry(String countryName)
    {
        Actions a = new Actions(driver);
        a.sendKeys(country,countryName).build().perform();

        waitForElementToAppear(results);
        selectCountry.click();
    }

    public Confirmationpage submitOrder()
    {
        submit.click();
        return new Confirmationpage(driver);
    }


}
