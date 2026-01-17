package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.webdriverUtilityClass;

public class MMTLoginPage {
	public webdriverUtilityClass wLib;
	public WebDriver driver;
	
@FindBy(xpath="//span[@class='commonModal__close']")
private WebElement initialPopup;

@FindBy(xpath="//p[@data-cy='LoginHeaderText']")
private WebElement loginCredential;
	
@FindBy(xpath="//img[@data-cy='signInByMailButton']")
private WebElement emailClick;
	
@FindBy(xpath="//input[@placeholder='Enter Email Address']")
private WebElement uN;

@FindBy(xpath="//span[.='Continue']")
private WebElement cONTINUE;

@FindBy(id="password")
private WebElement pWD;

@FindBy(xpath="//span[.='Login']")
private WebElement lOGIN;

@FindBy(xpath="//img[@alt='minimize']")
private WebElement aI;





public MMTLoginPage(WebDriver driver) {
	this.driver = driver;
    this.wLib = new webdriverUtilityClass();
    PageFactory.initElements(driver, this);
}

public void loginMMT() throws Throwable {
	wLib.chromeOption();
	initialPopup.click();
	
}

	
}
