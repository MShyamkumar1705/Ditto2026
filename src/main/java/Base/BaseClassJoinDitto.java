package Base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import genericUtility.ExtentReportUtility;
import genericUtility.webdriverUtilityClass;

public class BaseClassJoinDitto {
	public WebDriver driver;
    public webdriverUtilityClass wLib;
    public ExtentReportUtility extent;
    ExtentTest test;

    @BeforeTest
    @Parameters({"chrome"})
    public void launchBrowser() throws Throwable {
    	extent.getExtentReport();
        wLib = new webdriverUtilityClass();
        driver = wLib.launchBrowser("chrome");
        wLib.maximizeWindow(driver);
        wLib.implicitlyWait(driver);

        String url = wLib.readPropertyFile("URL1");
        wLib.openUrl(driver, url);
    }

    @AfterTest(alwaysRun = true)
    public void closeBrowser() {
        wLib.closeBroswer(driver);
    }
}
