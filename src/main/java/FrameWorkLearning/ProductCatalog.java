package FrameWorkLearning;

import ReusableCode.AbstractClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCatalog extends AbstractClass {
    WebDriver driver;

    public  ProductCatalog(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);

    }

    @FindBy(css = ".mb-3")
    List<WebElement> products;

    @FindBy(css = "[routerlink*='cart']")
            WebElement checkCart;



    By ProductBy = By.cssSelector(".mb-3");
    By addToCART = By.cssSelector(".card-body button:last-of-type");
    By toastMessage = By.cssSelector("#toast-container");
    By spinner = By.cssSelector(".ng-animating");
    By CheckCart = By.cssSelector("[routerlink*='cart']");





    public List<WebElement> getProductList(){
        setWait(ProductBy);
        return products;
    }
    public WebElement getProductByName(String itemName){
        WebElement prod = getProductList().stream().filter(cartItems->cartItems.findElement(By.cssSelector("b"))
                .getText().equals(itemName)).findFirst().orElse(null);
         return prod;

    }
    public CartPage addItem(String itemName) throws InterruptedException {
        WebElement prod = getProductByName(itemName);
        prod.findElement(addToCART).click();
        setWait(toastMessage);
        setWait2(spinner);
        Thread.sleep(5000);
        //setWait(CheckCart);
        checkCart.click();
        CartPage cartPage = new CartPage(driver);
        return cartPage;

    }




}
