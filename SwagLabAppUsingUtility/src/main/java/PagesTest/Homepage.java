package PagesTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	WebDriver  driver;
	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//span[text()='Admin']")
	private WebElement adminTab;
	
	@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addButton;
	@FindBy(xpath="(//div[@class='oxd-select-text-input'])[1]")
	public WebElement UserRole;
	@FindBy(xpath="(//span[text()='Admin'])[2]")
	public WebElement Admin;
	@FindBy(xpath="//span[text()='ESS']")
	public WebElement ESSRole;
	@FindBy(xpath="//div[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--active']//input")
	public WebElement EmployeeName;
	@FindBy(xpath="(//div[@class=\"oxd-autocomplete-option\"]//span)[1]")
	public WebElement SelectEmployeeName;
	@FindBy(xpath="(//div[@class='oxd-select-text-input'])[2]")
	public WebElement Userstatus;
	@FindBy(xpath="//span[text()='Enabled']")
	public WebElement Enabled;
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	public WebElement Username;
	@FindBy(xpath="(//input[@type='password'])[1]")
	public WebElement password;
	@FindBy(xpath="(//input[@type='password'])[2]")
	public WebElement Confirmpassword;
	@FindBy(xpath="//button[@type='submit']")
	public WebElement savebutton;
	@FindBy(xpath="//p[text()='Successfully Saved']")
	public WebElement SuccessMessage;
	@FindBy(xpath="(//span[text()='Required'])[1]")
	public WebElement RequiredMessage;
	@FindBy(xpath="//h6[text()='Dashboard']")
	public WebElement Dashboard;
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getAdminTab() {
		return adminTab;
	}
	public WebElement getAddButton() {
		return addButton;
	}
	public WebElement getUserRole() {
		return UserRole;
	}
	public WebElement getAdmin() {
		return Admin;
	}
	public WebElement getESSRole() {
		return ESSRole;
	}
	public WebElement getEmployeeName() {
		return EmployeeName;
	}
	public WebElement getSelectEmployeeName() {
		return SelectEmployeeName;
	}
	public WebElement getUserstatus() {
		return Userstatus;
	}
	public WebElement getEnabled() {
		return Enabled;
	}
	public WebElement getUsername() {
		return Username;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getConfirmpassword() {
		return Confirmpassword;
	}
	public WebElement getSavebutton() {
		return savebutton;
	}
	public WebElement getSuccessMessage() {
		return SuccessMessage;
	}
	public WebElement getRequiredMessage() {
		return RequiredMessage;
	}
	
}
