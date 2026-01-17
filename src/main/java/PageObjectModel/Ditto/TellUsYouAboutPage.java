package PageObjectModel.Ditto;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.webdriverUtilityClass;

public class TellUsYouAboutPage {
	public webdriverUtilityClass wLib;
	public WebDriver driver;
	
	@FindBy(xpath="//input[@name='Selfage']")
	private WebElement yourAge;
	
	@FindBy(xpath="//input[@name='pincode']")
	private WebElement pinCode;
	
	@FindBy(xpath="(//button[@type='submit']/span[normalize-space()='Calculate Premium'])[1]")
	private WebElement calculatePremium;
	
	
	public TellUsYouAboutPage(WebDriver driver){
		this.driver = driver;
	    this.wLib = new webdriverUtilityClass();
	    PageFactory.initElements(driver, this);
	}
	
	public void fillAboutPage() throws Throwable {
		
		yourAge.sendKeys("28");
		pinCode.sendKeys("744101");
		wLib.scrollDown(driver);
		Thread.sleep(2000);
		calculatePremium.click();
	}
}
