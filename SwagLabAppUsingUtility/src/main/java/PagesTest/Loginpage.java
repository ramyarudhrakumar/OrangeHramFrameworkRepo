package PagesTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.demoblaze.generic.webdriverutility.WebdriverUtility;

public class Loginpage extends WebdriverUtility {
	WebDriver  driver;
public Loginpage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
@FindBy(xpath="//a[text()='Log in']")
private WebElement logintab;
@FindBy(xpath="//input[@name='username']")
private WebElement usernameedit;
@FindBy(xpath="//input[@name='password']")
private WebElement passwodedit;
@FindBy(xpath="//button[@type='submit']")
private WebElement loginbtn;
public WebElement getLogintab() {
	return logintab;
}
public WebElement getUsernameedit() {
	return usernameedit;
}
public WebElement getPasswodedit() {
	return passwodedit;
}
public WebElement getLoginbtn() {
	return loginbtn;
}
public void logintoapp( String url,String username, String password) {
	//logintab.click();
	waitForPageToLoad(driver);
	driver.get(url);
	usernameedit.sendKeys(username);
	passwodedit.sendKeys(password);
	loginbtn.click();
}
}
