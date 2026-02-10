package PagesTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class searchEmployeePage {
    WebDriver driver;
	public searchEmployeePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="")
	private WebElement test1;
}
