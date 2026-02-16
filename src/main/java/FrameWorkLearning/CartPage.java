package FrameWorkLearning;

import ReusableCode.AbstractClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbstractClass{

        WebDriver driver;

        public  CartPage(WebDriver driver){
            super(driver);
            this.driver = driver;
            PageFactory.initElements(driver,this);

        }

    @FindBy(css = ".cartSection h3")
    List<WebElement> cartProduct;
    @FindBy(css = ".totalRow button")
    WebElement cheoutEle;




    public Boolean checkCartItem(String itemName){

        Boolean match = cartProduct.stream().anyMatch(CartProducts->CartProducts.getText().equalsIgnoreCase(itemName));

        return match;
    }
    public CheckOutPage checkOut(){
        cheoutEle.click();
        CheckOutPage checkOutPage = new CheckOutPage(driver);
        return checkOutPage;


    }



}
