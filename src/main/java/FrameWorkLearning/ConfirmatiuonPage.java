package FrameWorkLearning;

import ReusableCode.AbstractClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmatiuonPage extends AbstractClass {

    WebDriver driver;
    public ConfirmatiuonPage(WebDriver driver){

        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);

    }
    @FindBy(css = ".hero-primary")
    WebElement ConfmMessage;

    public String ConfirmationMessage(){
        return ConfmMessage.getText();

    }
}
