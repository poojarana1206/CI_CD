package FrameWorkLearning;

import ReusableCode.AbstractClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractClass {
    WebDriver driver;

    public LandingPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "userEmail")
    WebElement userEmail;

    @FindBy(id = "userPassword")
    WebElement password;

    @FindBy(id = "login")
    WebElement login;
    @FindBy(css = "[class*='flyInOut']")
    WebElement textMsg;

    public String getText()
    {
        visiblityofEle(textMsg);
        return textMsg.getText();

    }
    public ProductCatalog loginPage(String email, String Userpassword) {
        userEmail.sendKeys(email);
        password.sendKeys(Userpassword);
        login.click();
        ProductCatalog productCatalog = new ProductCatalog(driver);
        return productCatalog;
    }

    public void goTo() {
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
    }
}
