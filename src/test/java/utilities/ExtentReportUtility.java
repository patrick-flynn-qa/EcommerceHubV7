package utilities;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportUtility implements ITestListener {

    ExtentSparkReporter sparkReporter;
    static ExtentReports extent;
    static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    String repName;

    public synchronized void onStart(ITestContext context) {
        if (extent != null) {
            return;
        }
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        repName = "Test-Report-" + timeStamp + ".html";
        sparkReporter = new ExtentSparkReporter("./reports/" + repName);
        sparkReporter.config().setReportName("Ecommerce Test Report");
        sparkReporter.config().setDocumentTitle("Test Results");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Computer Name","localhost");
        extent.setSystemInfo("Environment","QA");
        extent.setSystemInfo("Tester Name","Patrick");
        extent.setSystemInfo("OS", "macOS 27.2.1");
    }

    public void onTestStart(ITestResult result) {
        String name = result.getTestContext().getName() + " - " + result.getMethod().getMethodName();
        test.set(extent.createTest(name));
    }

    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test passed");
    }

    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "Test failed: " + result.getThrowable());

        try {
            String imgPath = new BaseClass().captureScreen(result.getName());
            test.get().addScreenCaptureFromPath(imgPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test skipped");
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
