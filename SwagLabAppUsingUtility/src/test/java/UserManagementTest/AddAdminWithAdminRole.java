package UserManagementTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.demoblaze.generic.fileutility.ExcelUtility;
import com.comcast.demoblaze.generic.webdriverutility.JavaUtility;
import com.comcast.demoblaze.generic.webdriverutility.WebdriverUtility;

import BaseTest.BaseClass;
import PagesTest.Homepage;
@Listeners(BaseTest.listenerutility.class)
public class AddAdminWithAdminRole extends BaseClass {
@Test(groups="smokeTest")
public void AddAdminWithAdminRole() throws InterruptedException, EncryptedDocumentException, IOException {
    WebdriverUtility wutility = new WebdriverUtility();
    ExcelUtility elib = new ExcelUtility();
	Homepage hp = new Homepage(getDriver());
	WebdriverUtility wlib = new WebdriverUtility();
	JavaUtility jlib = new JavaUtility();
	wlib.waitForPageToLoad(getDriver());
	String ActTitle = hp.Dashboard.getText();
	Assert.assertEquals("Dashboard",ActTitle );
	hp.getAdminTab().click();
	hp.getAddButton().click();
	hp.UserRole.click();
	hp.Admin.click();
	hp.EmployeeName.sendKeys(elib.getDataFromExcel("TestData", 1, 0));
	wutility.moveToElement(getDriver(), hp.SelectEmployeeName);
	hp.SelectEmployeeName.click();
	hp.Userstatus.click();
	hp.Enabled.click();
	hp.Username.sendKeys(elib.getDataFromExcel("TestData", 1, 1));
	hp.password.sendKeys(elib.getDataFromExcel("TestData", 1, 2));
	hp.Confirmpassword.sendKeys(elib.getDataFromExcel("TestData", 1, 2));
	hp.savebutton.click();
	wlib.waitForElementPresent(driver, hp.SuccessMessage);
	String SccMsg = hp.SuccessMessage.getText();
	Assert.assertEquals("Successfully Saved", SccMsg);
	
	
}
}
