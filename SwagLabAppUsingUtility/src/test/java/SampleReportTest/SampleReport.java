package SampleReportTest;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReport {
	@Test
	public void createContact() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//spark report config
TakesScreenshot ts = (TakesScreenshot)driver;
String filepath  = ts.getScreenshotAs(OutputType.BASE64);

ExtentSparkReporter spark = new ExtentSparkReporter("./extentreport/report.html");
spark.config().setDocumentTitle("OrangeHRM test Suite Result");
spark.config().setReportName("OrangeHRM REports");
spark.config().setTheme(Theme.DARK);
//add environment information & create test
ExtentReports reports = new ExtentReports();
reports.attachReporter(spark);
reports.setSystemInfo("OS", "windows-10");
 ExtentTest test=reports.createTest("createCotactTest");
 test.log(Status.INFO, "login to app");
 test.log(Status.INFO, "Navigate to contact page");
 test.log(Status.INFO, "create Contact");
 if("HDFC".equals("HFDC")) {
	 test.log(Status.PASS, "contact is created");
 }else {
	// test.log(Status.FAIL, "contact is not created");
	 test.addScreenCaptureFromBase64String(filepath , "ErrorFile");
 }
reports.flush();
}
}
