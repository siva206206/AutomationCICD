import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTest {

    public WebDriver driver;
    Landingpage landingpage;//Initializing here to make it available all over.

    public WebDriver initializeDriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream input = new FileInputStream(System.getProperty("user.dir") + "/src/test/java/GlobalData.properties");
        prop.load(input);
        String browserName = prop.getProperty("browser"); //get browser from properties file and store in a string
        if (browserName.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            driver = new EdgeDriver();
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.manage().window().maximize();
        return driver;
    }


    public List<HashMap<String, String>> getJsondataToMap(String filePath) throws IOException {
        // //read json to string
        String jsonContent=  FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);
        // convert string to hashmap
        ObjectMapper mapper=new ObjectMapper();
        List<HashMap<String,String>> data= mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() {});
        return data;
    }


    @BeforeMethod(alwaysRun = true)
    public Landingpage launchApplication() throws IOException {
        driver = initializeDriver();
        landingpage=new Landingpage(driver);
        landingpage.goTo();
        return landingpage;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown()
    {
        driver.close();
    }
}