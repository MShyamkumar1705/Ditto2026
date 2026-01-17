package MakeMyTropScripts;

import java.io.Console;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseClassMakeMyTrip;
import PageObjectModel.MMTLoginPage;
import PageObjectModel.MakeMyTripHotelsPage;
import genericUtility.webdriverUtilityClass;

public class makeMyTripScripts extends BaseClassMakeMyTrip {
	
	@Test(priority = -1)
	public void allHotels() throws Throwable {
		
		ChromeOptions options = new ChromeOptions();

		options.setExperimentalOption("excludeSwitches",
		        new String[]{"enable-automation"});
		options.setExperimentalOption("useAutomationExtension", false);
		options.addArguments("--disable-infobars");

		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
//		driver.findElement(By.xpath("//img[@data-cy='signInByMailButton']")).click();
//		driver.findElement(By.xpath("//input[@placeholder='Enter Email Address']")).sendKeys("samdhruv05@gmail.com");
//	    
//		WebElement element = driver.findElement(By.xpath("//span[.='Continue']"));
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	    
	//driver.findElement(By.xpath("//input[@placeholder='Enter Mobile Number']")).sendKeys("7358765904");
		
	}
	
	@Test
	public void allHotelMMT() throws Throwable {
		MakeMyTripHotelsPage mp=new MakeMyTripHotelsPage(driver);
		mp.searchHotels();
		
	}
	
	
	
}
