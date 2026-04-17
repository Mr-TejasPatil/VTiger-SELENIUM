package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListnersImplementation implements ITestListener{
	
	
	ExtentReports reports;
	ExtentTest test;
	JavaUtility jU = new JavaUtility();
	String dateTimestamp = jU.getCalendarDetails("dd-MM-YYYY hh-mm-ss");;

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		
		System.out.println(methodName+"--On Test Start executed");
		
		test = reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		
		
		
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"--On Test Start success");
		
		test.log(Status.PASS, methodName+" ---Sucessfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();    
		System.out.println(methodName+"--On Test Failure executed");
		
		
		test.log(Status.FAIL, methodName+"--- Test Failed");
		test.log(Status.INFO, result.getThrowable());
		
		
		
		
		
		
		
	
		
		String screenShotName = methodName+dateTimestamp;
		
		
		SeleniumUtility sUt = new SeleniumUtility();
		
		
		
		try {
//			sUt.webPageScreenshot(BaseCLass.sDriver, screenShotName);
			String path = sUt.webPageScreenshot(BaseCLass.sDriver, screenShotName);
			
			test.addScreenCaptureFromPath(path);
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
		System.out.println(methodName+"--On Test Skipped executed");
		
		test.log(Status.SKIP, methodName+"--- Test Skipped");
		
		
	}

//	@Override
//	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
//		// TODO Auto-generated method stub
//		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
//	}
//
//	@Override
//	public void onTestFailedWithTimeout(ITestResult result) {
//		// TODO Auto-generated method stub
//		ITestListener.super.onTestFailedWithTimeout(result);
//	}

	@Override
	public void onStart(ITestContext context) {
		
		System.out.println("--On Start executed");
		
		
//		Configuration of report
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extent-Report\\report-"+dateTimestamp+".html");
		
		reporter.config().setDocumentTitle("Extent Report");
		
		reporter.config().setReportName("V Tiger");
		
		reporter.config().setTheme(Theme.DARK);
		
		
//	 creating an Empty report
		
		reports = new ExtentReports();
		
		reports.attachReporter(reporter);
		
		reports.setSystemInfo("Base URL: ", "http://localhost:8888");
		
		reports.setSystemInfo("Base Browser: ", "Chrome");
		reports.setSystemInfo("Base Platform: ", "Windows");
		reports.setSystemInfo("Test Engineer: ", "Tejas");
	
		
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("-- On Finish Executed");
		
		
		
		reports.flush();
	
	}

}
