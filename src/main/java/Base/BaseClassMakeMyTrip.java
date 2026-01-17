package Base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import genericUtility.webdriverUtilityClass;

public class BaseClassMakeMyTrip {
	 public WebDriver driver;
	    public webdriverUtilityClass wLib;

	    @BeforeTest
	    @Parameters({"chrome"})
	    public void launchBrowser() throws Throwable {

	        wLib = new webdriverUtilityClass();
	        driver = wLib.launchBrowser("chrome");
	        wLib.maximizeWindow(driver);
	        wLib.implicitlyWait(driver);

	        String url = wLib.readPropertyFile("URL");
	        wLib.openUrl(driver, url);
	    }

	    @AfterTest
	    public void closeBrowser() {
	        wLib.closeBroswer(driver);
	    }

}
