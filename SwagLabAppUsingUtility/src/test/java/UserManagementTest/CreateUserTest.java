package UserManagementTest;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.demoblaze.generic.fileutility.ExcelUtility;
import com.comcast.demoblaze.generic.fileutility.FileUtility;

import Pages.Loginpage;
import dev.failsafe.internal.util.Assert;

public class CreateUserTest {

	public static void main(String[] args) throws Throwable {
		FileUtility file = new FileUtility();
		ExcelUtility excel = new ExcelUtility();

		String BROWSER = file.getDataFromPropertiesFile("browser");
		String URL = file.getDataFromPropertiesFile("url");
		String USERNAME = file.getDataFromPropertiesFile("username");
		String PASSWORD = file.getDataFromPropertiesFile("password");

		WebDriver driver = null;

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			new ChromeDriver();
		}
		driver.get(URL);
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		Loginpage login = new Loginpage(driver);
		Thread.sleep(3000);
	//  login.logintoapp(USERNAME, PASSWORD);
		String actualtitle = driver.getTitle();
		String expectedtitle = "OrangeHRM";
		assertEquals(actualtitle, expectedtitle);

	}
}
