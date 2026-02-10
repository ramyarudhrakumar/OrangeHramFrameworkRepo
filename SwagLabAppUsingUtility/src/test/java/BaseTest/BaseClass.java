package BaseTest;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.demoblaze.generic.fileutility.FileUtility;

import PagesTest.Loginpage;
import PagesTest.LogoutPage;

public class BaseClass {
	FileUtility flib = new FileUtility();
	public WebDriver driver = null;
	public  static WebDriver sdriver=null;
	public ExtentSparkReporter spark;
	public ExtentTest test;
	public ExtentReports reports;
	@BeforeSuite(groups={"smokeTest" ,"regressionTest"})
	public void configBS() {
		spark = new ExtentSparkReporter("./extentreport/report.html");
		spark.config().setDocumentTitle("OrangeHRM test Suite Result");
		spark.config().setReportName("OrangeHRM REports");
		spark.config().setTheme(Theme.DARK);
		//add environment information & create test
	    reports = new ExtentReports();
		reports.attachReporter(spark);
		reports.setSystemInfo("OS", "windows-10");
		reports.setSystemInfo("BROWSER", "CHROME_100");
	}
//	@Parameters("BROWSER")
//	@BeforeClass(groups={"smokeTest" ,"regressionTest"})
//	public void configBC(String browser) throws IOException {
//		System.out.println("Bowser Launched Successfully");
//		String BROWSER = browser;
//				//flib.getDataFromPropertiesFile("browser");
//		
//	
//
//		if (BROWSER.equals("chrome")) {
//			setDriver(new ChromeDriver());
//		} else if (BROWSER.equals("firefox")) {
//			setDriver(new FirefoxDriver());
//		} else if (BROWSER.equals("edge")) {
//			setDriver(new EdgeDriver());
//		} else {
//			new ChromeDriver();
//		}
//		//driver.get(URL);
//	}
	@BeforeClass(groups={"smokeTest" ,"regressionTest"})
	public void configBC() throws IOException {
		System.out.println("Bowser Launched Successfully");
		//String BROWSER = flib.getDataFromPropertiesFile("browser");
		String BROWSER = System.getProperty("browser");
	

		if (BROWSER.equals("chrome")) {
			setDriver(new ChromeDriver());
		} else if (BROWSER.equals("firefox")) {
			setDriver(new FirefoxDriver());
		} else if (BROWSER.equals("edge")) {
			setDriver(new EdgeDriver());
		} else {
			new ChromeDriver();
		}
		sdriver = driver;
	}

@BeforeMethod(groups={"smokeTest" ,"regressionTest"})
	
public void configBM() throws Throwable {
		System.out.println("Successfully Login");
		Loginpage lp = new Loginpage(getDriver());
		//String URL = flib.getDataFromPropertiesFile("url");
		//String USERNAME =flib.getDataFromPropertiesFile("username");
		//String PASSWORD = flib.getDataFromPropertiesFile("password");
		String URL =System.getProperty("url");
		String USERNAME =System.getProperty("username");
		String PASSWORD = System.getProperty("password");
		lp.logintoapp(URL, USERNAME,PASSWORD);
		
		
	}

@AfterMethod	
public void configAM() {
	   System.out.println("Successfully logout");
	   LogoutPage logout = new LogoutPage(getDriver());
	   logout.getLogoutDropdown().click();
	   logout.getLogoutBtn().click();
	}
@AfterClass(groups={"smokeTest" ,"regressionTest"})
public void configAC() {
	getDriver().quit();
}
@AfterSuite(groups={"smokeTest" ,"regressionTest"})

public void configAS() {
	 if (reports != null) {
	        reports.flush();
	    }
}
public WebDriver getDriver() {
	return driver;
}
public void setDriver(WebDriver driver) {
	this.driver = driver;
}

}
