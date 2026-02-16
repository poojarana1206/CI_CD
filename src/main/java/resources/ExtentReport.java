package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {
    public static ExtentReports getExtentReport(){
        String path = System.getProperty("user.dir") + "//report//index.html";

        ExtentSparkReporter  reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("Pooja's Automation");
        reporter.config().setDocumentTitle("Test Automation");

        ExtentReports  extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Pooja");
        extent.createTest(path);

        return extent;


    }
}
