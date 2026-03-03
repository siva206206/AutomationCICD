import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Abstractcomponent {

    @FindBy(css = "[routerlink*='cart']")
    WebElement cartHeader;

    @FindBy(css = "[routerlink*='myorders']")
    WebElement orderHeader;

WebDriver driver;
    public Abstractcomponent(WebDriver driver) {
    this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    public void waitForElementToAppear(By findBy) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
    wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    public void waitForElementToDisppear(WebElement ele) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.invisibilityOf(ele));
    }

    public void waitForWebelementToAppear(WebElement findBy) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.visibilityOf(findBy));
    }

    public Cartpage goToCartPage()
    {
        cartHeader.click();
        Cartpage cartpage=new Cartpage(driver);
        return cartpage;
    }

    public OrderPage goToOrderPage()
    {
        orderHeader.click();
        OrderPage orderpage=new OrderPage(driver);
        return orderpage;
    }
}
