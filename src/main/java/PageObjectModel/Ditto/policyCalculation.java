package PageObjectModel.Ditto;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import genericUtility.webdriverUtilityClass;

public class policyCalculation {
	public webdriverUtilityClass wLib;
	public WebDriver driver;
	
	@FindBy(xpath="//span[normalize-space()='₹13,680.00']/../span[normalize-space()='Base Premium']/..")
	private WebElement basePremium;
	
	@FindBy(xpath="(//span[normalize-space()='₹68.40'])[1]")
	private WebElement riderSelected;
	
	@FindBy(xpath="//span[normalize-space()='Total Premium']/following-sibling::span")
	private WebElement totalPremium;
	
	
	public policyCalculation(WebDriver driver){
		this.driver = driver;
	    this.wLib = new webdriverUtilityClass();
	    PageFactory.initElements(driver, this);
	}
	public void printSumOfPolicy() throws Throwable {
		wLib.implicitlyWait(driver);
		Thread.sleep(3000);
		String basePremiumText = basePremium.getText();
		Thread.sleep(3000);
		String riderSelectedText=riderSelected.getText();
		wLib.scrollDown(driver);
		Thread.sleep(3000);
		String totalPremiumText=totalPremium.getText();
		
		
		System.out.println(basePremiumText);
		System.out.println(riderSelectedText);
		System.out.println(totalPremiumText);
		
	}
	
	public void comapreTheSums() throws Throwable {
		Thread.sleep(3000);
		String basePremiumText = basePremium.getText();
		Thread.sleep(3000);
		String riderSelectedText=riderSelected.getText();
		wLib.scrollDown(driver);
		Thread.sleep(3000);
		String totalPremiumText=totalPremium.getText();
		
		double base = wLib.convertAmount(basePremiumText);
		double rider = wLib.convertAmount(riderSelectedText);
		double total = wLib.convertAmount(totalPremiumText);
		
		System.out.println(base);
		System.out.println(rider);
		System.out.println(total);
		
		double calculatedTotal = base+rider;
		 Assert.assertNotEquals(calculatedTotal, total, 1.0,
	                "Total premium calculation mismatch");
		
		
		}
	
	
	
}
