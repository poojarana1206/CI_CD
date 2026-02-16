package StandAlonePage;
import FrameWorkLearning.*;
import FrameWorkLearning.TestComponent.BaseTest;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.internal.Debug;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class EndToEndTesting extends BaseTest {

    @Test(dataProvider = "getData" )
    public  void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException {

       // String item = "ZARA COAT 3";
        //email = xyzrana@gmail.com
        //password = Xyz@1234
        //email = xyzrana1@gmail.com
        ProductCatalog productCatalog = landingPage.loginPage(input.get("email"), input.get("password"));
        List<WebElement> cartItem = productCatalog.getProductList();
        productCatalog.getProductByName(input.get("name"));
        CartPage cartPage = productCatalog.addItem(input.get("name"));
        Boolean match = cartPage.checkCartItem(input.get("name"));
        Assert.assertTrue(match);
        CheckOutPage checkOutPage = cartPage.checkOut();

        checkOutPage.selectCountry("India");
        ConfirmatiuonPage ConfirmatiuonPage = checkOutPage.submit();
        String confirmMessage = ConfirmatiuonPage.ConfirmationMessage();

        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
        System.out.println(confirmMessage);





    }


    @DataProvider
   /* public Object[][] getData(){
       return new Object[][]  {{"xyzrana@gmail.com", "Xyz@1234", "ZARA COAT 3"}, {"xyzrana1@gmail.com","Xyz@1234" ,"ADIDAS ORIGINAL"} };


    }*/

    public Object[][] getData() throws IOException {
//        HashMap<String,String> map = new HashMap<String,String>();
//        map.put("email", "xyzrana@gmail.com");
//        map.put("password" , "Xyz@1234");
//        map.put("name", "ZARA COAT 3");
//        HashMap<String,String> map1 = new HashMap<String,String>();
//        map1.put("email", "xyzrana1@gmail.com");
//        map1.put("password" , "Xyz@1234");
//        map1.put("name", "ADIDAS ORIGINAL");
       List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir") + "//src//main//java//JasonData//data//data.json");
        return new Object[][] {{data.get(0)}, {data.get(1)}};
    }
}
