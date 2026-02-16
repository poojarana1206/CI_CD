package FrameWorkLearning.TestComponent;

import FrameWorkLearning.CartPage;
import FrameWorkLearning.CheckOutPage;
import FrameWorkLearning.ConfirmatiuonPage;
import FrameWorkLearning.ProductCatalog;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidation extends BaseTest{
    @Test(retryAnalyzer=Retry.class)
    public  void submitOrder() throws InterruptedException, IOException {

        //email = xyzrana@gmail.com
        //password = Xyz@1234
         landingPage.loginPage("xyzrHna@gmail.com", "Xyz@1234");
        String text = landingPage.getText();
        Assert.assertEquals("Incorrect email or password.", text);



    }


}
