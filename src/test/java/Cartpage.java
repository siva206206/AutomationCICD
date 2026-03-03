import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Cartpage extends Abstractcomponent {

    WebDriver driver;

    public Cartpage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css=".totalRow button")
    WebElement checkoutEle;
    @FindBy(css=".cartSection h3")
    private List<WebElement> productTitles;

    public Boolean verifyProductDisplay(String productName)
    {
    Boolean match = productTitles.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
    return match;
    }

    public Checkoutpage goToCheckOut()
    {
        checkoutEle.click();
        return new Checkoutpage(driver);
    }
}
