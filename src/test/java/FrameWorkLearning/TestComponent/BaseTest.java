package FrameWorkLearning.TestComponent;

import FrameWorkLearning.LandingPage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTest {

    public  WebDriver driver;
    public LandingPage landingPage;

  public WebDriver initializer() throws IOException {

      Properties prop = new Properties();
      //C:\Users\chauh\OneDrive\Desktop\Learning Codes\LLD\Parking-lot-design\FrameWork\src\main\java\resources\GlobalProperties.properties
      FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\resources\\GlobalProperties.properties");
      prop.load(fis);
      String browserName = prop.getProperty("Browser");

      if(browserName.equalsIgnoreCase("chrome")) {
          ChromeOptions options = new ChromeOptions();
          //WebDriverManager.Chromedriver().setop();
          options.addArguments("headless");
           driver = new ChromeDriver(options);

      }
      else if (browserName.equalsIgnoreCase("firefox")) {
          
      }
      else if (browserName.equalsIgnoreCase("edge")) {

      }
      //driver.manage().window().maximize();
      driver.manage().window().setSize(new Dimension(1440, 900));//full screen


      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
      return driver;


  }

    public List<HashMap<String, String>> getJsonDataToMap(String path) throws IOException {
        //read json to string
        String jsonContent = FileUtils.readFileToString(new File(path), StandardCharsets.UTF_8);

        //STRING TO HASHMAP DATA BINDER
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
        });
        return data;


    }
    public String getScreenShot(String testCaseName , WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot)driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
        FileUtils.copyFile(source,file);
        //return System.getProperty(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
        return file.getAbsolutePath();
    }

  @BeforeMethod
  public LandingPage LaunchingPage() throws IOException {

      driver = initializer();

       landingPage = new LandingPage(driver);
      landingPage.goTo();
      return landingPage;

  }
  @AfterMethod
    public void closeBrowser(){
      driver.close();
  }
}

