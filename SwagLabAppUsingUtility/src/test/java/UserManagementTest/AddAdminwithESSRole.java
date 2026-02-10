package UserManagementTest;

import org.testng.annotations.Test;

import com.comcast.demoblaze.generic.webdriverutility.WebdriverUtility;

import BaseTest.BaseClass;
import PagesTest.Homepage;

public class AddAdminwithESSRole extends BaseClass {
	@Test
	public void AddAdminWithEssRole() {
	 WebdriverUtility wutility = new WebdriverUtility();
		Homepage hp = new Homepage(getDriver());
		//WebdriverUtility wlib = new WebdriverUtility();
		wutility.waitForPageToLoad(getDriver());
		hp.getAdminTab().click();
		hp.getAddButton().click();
		hp.UserRole.click();
		hp.ESSRole.click();
		hp.EmployeeName.sendKeys("Ra");
		//wutility.waitForElementPresent(getDriver(), hp.EmployeeName);
		wutility.moveToElement(getDriver(), hp.SelectEmployeeName);
		hp.SelectEmployeeName.click();
		hp.Userstatus.click();
		hp.Enabled.click();
		//wutility.wait(1000);
		hp.Username.sendKeys("Ramya123");
		hp.password.sendKeys("123Ramya");
		hp.Confirmpassword.sendKeys("123Ramya");
		hp.savebutton.click();
		
}
}