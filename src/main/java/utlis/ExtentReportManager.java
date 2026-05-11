package utlis;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.BaseTest1;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;


    public void onStart(ITestContext context) {

        String repName = "test-Report.html";

        sparkReporter = new ExtentSparkReporter("./reports/" + repName);
        sparkReporter.config().setDocumentTitle("Automation Report");
        sparkReporter.config().setReportName("Test Execution Report");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));

        String browser = context.getCurrentXmlTest().getParameter("browser");
        extent.setSystemInfo("Browser", browser);
    }

    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName()); // 
    }

    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test case PASSED is: " + result.getName());
    }

    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, "Test case FAILED is: " + result.getName());
        test.log(Status.FAIL, result.getThrowable());

        try {
           
            String imgPath = ((BaseTest1) result.getInstance()).captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "Test case SKIPPED is: " + result.getName());
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
