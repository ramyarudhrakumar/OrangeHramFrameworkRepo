package UserManagementTest;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReport {
//spark report configuration
@Test
public void createTest() {
ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report.html");
spark.config().setDocumentTitle("OangeHRM testSuite Result");
spark.config().setReportName("CRM Report");
spark.config().setTheme(Theme.DARK);

//add environment information
ExtentReports report  = new ExtentReports();
report.attachReporter(spark);
System.out.println("login to app");
report.setSystemInfo("OS", "Windows-10");
ExtentTest test=report.createTest("createtest");

test.log(Status.INFO,"Login to app");
test.log(Status.INFO, "navigate to contact page");
test.log(Status.INFO, "create account");
if("HDFC".equals("HFDC")) {
test.log(Status.PASS, "contact is created");
}else {
	test.log(Status.FAIL, "contact is not created");
}
report.flush();
}
}