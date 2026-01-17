package PageObjectModel.Ditto;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.webdriverUtilityClass;

public class joinDittoPage {
	public webdriverUtilityClass wLib;
	public WebDriver driver;
	
	@FindBy(xpath="//span[normalize-space()='HDFCERGO']/following-sibling::span[normalize-space()='Optima Secure']")
	private WebElement HDFCcergo;
	
	@FindBy(xpath="//button[@Type='button']/span/span[normalize-space()='Next']")
	private WebElement firstNext;
	
	@FindBy(xpath="//button[@Type='button']/span/span[normalize-space()='Next']")
	private WebElement secondNext;
	
	@FindBy(xpath="//button[@Type='button']/span/span[normalize-space()='Next']")
	private WebElement thirdNext;
	
	@FindBy(xpath="//span[span[normalize-space()='Continue']]")
	private WebElement lastContinue;
	
	public joinDittoPage(WebDriver driver){
		this.driver = driver;
	    this.wLib = new webdriverUtilityClass();
	    PageFactory.initElements(driver, this);
	}
	
	public void ditto() throws Throwable {
		HDFCcergo.click();
		wLib.scrollDown(driver);
		Thread.sleep(2000);
		firstNext.click();
		wLib.scrollDown(driver);
		Thread.sleep(2000);
		secondNext.click();
		wLib.scrollDown(driver);
		Thread.sleep(2000);
		thirdNext.click();
		wLib.scrollDown(driver);
		Thread.sleep(2000);
		lastContinue.click();
		
	}
	

}
