package BaseTest;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class listenerutility implements ITestListener,ISuiteListener {
	public ExtentReports report;
	ExtentTest test;
public void onStart(ISuite suite) {
	System.out.println("Report Configuration");
	ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report.html");
	spark.config().setDocumentTitle("OangeHRM testSuite Result");
	spark.config().setReportName("CRM Report");
	spark.config().setTheme(Theme.DARK);

	//add environment information
	report  = new ExtentReports();
	report.attachReporter(spark);
	System.out.println("login to app");
	report.setSystemInfo("OS", "Windows-10");
}
public void onFinish(ISuite suite) {
	System.out.println("Report Backup");
	report.flush();
}
public void onTestStart(ITestResult result) {
	System.out.println("==== ==="+result.getMethod().getMethodName()+"====START====");
	test=report.createTest(result.getMethod().getMethodName());
	test.log(Status.INFO, result.getMethod().getMethodName()+"==> Started <==");
}
public void onTestSuccess(ITestResult result) {
	System.out.println("==== ==="+result.getMethod().getMethodName()+"====End====");
	test.log(Status.PASS, result.getMethod().getMethodName()+"==> Completed <==");
}
public void onTestFailure(ITestResult result) {
	 String testName =result.getMethod().getMethodName();
	 String time = new Date().toString().replace(" ", "_").replace(":", "_");
	 TakesScreenshot ts = (TakesScreenshot)BaseClass.sdriver;
	 String srcFile = ts.getScreenshotAs(OutputType.BASE64);
//	 try {
//		FileUtils.copyFile(srcFile, new File("./screenshot/"+testName+ "+"+time+".png"));
//	} catch (IOException e) {
//		
//		e.printStackTrace();
//	}
test.addScreenCaptureFromBase64String(srcFile,testName+"_"+time);
test.log(Status.FAIL, result.getMethod().getMethodName()+"==> Failed <==");
	 
}

}
