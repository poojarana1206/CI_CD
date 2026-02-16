package FrameWorkLearning.TestComponent;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import resources.ExtentReport;

import java.io.IOException;


public class Listeners extends BaseTest implements ITestListener{
    ExtentTest test;

    ExtentReports extent = ExtentReport.getExtentReport();

    public void onTestStart(ITestResult result){


       test = extent.createTest(result.getMethod().getMethodName());

    }

    public void onTestSuccess(ITestResult result){
        test.log(Status.PASS, "Test Pass");


    }
    public void onTestFailure(ITestResult result){

        test.fail(result.getThrowable());
        try {
            driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        String filepath = null;
        try {
            filepath = getScreenShot(result.getMethod().getMethodName(),driver);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        test.addScreenCaptureFromPath(filepath,result.getMethod().getMethodName());


        //screenshot


    }

    public void onTestSkipped(ITestResult result){

    }
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

    public void onTestFailedWithTimeout(ITestResult result) {
        this.onTestFailure(result);
    }

    public void onStart(ITestContext context) {
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }






}
