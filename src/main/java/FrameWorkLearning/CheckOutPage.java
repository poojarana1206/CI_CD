package FrameWorkLearning;

import ReusableCode.AbstractClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage extends AbstractClass {

    WebDriver driver;
    public  CheckOutPage(WebDriver driver){

        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);

    }
    @FindBy(css = "[placeholder='Select Country']")
    WebElement country;
    @FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
    WebElement selectCountry;
    @FindBy(css = ".action__submit")
      WebElement submit;

    By result = By.cssSelector(".ta-results");


    public  void selectCountry(String countryName){
        Actions a = new Actions(driver);
        a.sendKeys((country), countryName).build().perform();
        setWait(result);
        selectCountry.click();

    }
    public ConfirmatiuonPage submit(){
        submit.click();
        ConfirmatiuonPage ConfirmatiuonPage = new ConfirmatiuonPage(driver);
        return ConfirmatiuonPage;


    }

}
