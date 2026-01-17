package PageObjectModel.Ditto;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.webdriverUtilityClass;

public class healthInsuranceDitto {
	
	public webdriverUtilityClass wLib;
	public WebDriver driver;
	
	@FindBy(xpath="(//div[@class='_memberGender_ivmca_18' and normalize-space()='Male'])[1]")
	private WebElement selfMale;
	
	@FindBy(xpath="//span[span[normalize-space()='Next step']]")
	private WebElement nextStep;
	
	
	public healthInsuranceDitto(WebDriver driver){
		this.driver = driver;
	    this.wLib = new webdriverUtilityClass();
	    PageFactory.initElements(driver, this);
	}
	
	public void healthInsDitto() throws Throwable {
		Thread.sleep(2000);
		
		//wLib.explicitlyWait(driver, selfMale);
		selfMale.click();
		//wLib.scrollToElement(driver, nextStep);
		Thread.sleep(2000);
		nextStep.click();
	}

}
