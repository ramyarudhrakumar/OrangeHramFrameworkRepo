package PagesTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {
	WebDriver  driver;
public LogoutPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}

@FindBy(xpath="//p[@class='oxd-userdropdown-name']")
private WebElement logoutDropdown;
@FindBy(xpath="//a[text()='Logout']")
private WebElement logoutBtn;


public WebElement getLogoutDropdown() {
	return logoutDropdown;
}

public WebElement getLogoutBtn() {
	return logoutBtn;
}

public void logout() {
	logoutDropdown.click();
	logoutBtn.click();
}
}
