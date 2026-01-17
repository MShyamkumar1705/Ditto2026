package genericUtility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class webdriverUtilityClass {
public WebDriver driver;
	
	
public WebDriver launchBrowser(String browser) {
	        WebDriver driver = null;

	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver(chromeOption()); 
	        }


	        return driver;
	    }
	    public void openUrl(WebDriver driver, String url) {
	        driver.get(url);
	    }
	    
	    
	public void closeBroswer(WebDriver driver) {
		if (driver != null) {
            driver.quit();
        }
		else {
			driver.close();
		}
	}
	
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void implicitlyWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	public void explicitlyWait(WebDriver driver,WebElement aI) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement clickOp = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("aI")));
		clickOp.click();
	}
	public String waitAndGetText(WebDriver driver, WebElement element) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(element));
	    return element.getText();
	}
	
	
	public String readPropertyFile(String key) throws Throwable {
		File f=new File("./TestData/TestData.properties");
		FileInputStream fis=new FileInputStream(f);
		Properties p=new Properties();
		p.load(fis);
		String data=p.getProperty(key);
		return data;
	}
	public static String getCurrentDay() {
        return String.valueOf(LocalDate.now().getDayOfMonth());
    }

    public static String getFormattedDate() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("EEE MMM dd yyyy"));
    }
    
    public ChromeOptions chromeOption() {
    	ChromeOptions options = new ChromeOptions();

        options.setExperimentalOption("excludeSwitches",
                new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        options.addArguments("--disable-infobars");

        return options;
    }
    
    public void clickRandom(WebDriver driver) {
    	Actions actions = new Actions(driver);
    	 int randomY = 200 + new Random().nextInt(400);
    	 actions.moveByOffset(10, randomY).click().perform();
    	 
    	
    }
    
   
    	 public void selectDropDownWithoutSelectTag(List<WebElement> cityList, String cityName) {
    		 for(WebElement listName:cityList) {
    				String text = listName.getText();
    				System.out.println(text);
    				if(text.equalsIgnoreCase(cityName));
    				listName.click();
    				break;
    			}
    }
    	 public void clickOutsideSafely() {
    		    JavascriptExecutor js = (JavascriptExecutor) driver;
    		    js.executeScript("document.body.click();");
    		}
    	 
    	 public void scrollDown(WebDriver driver) {
    		 JavascriptExecutor js = (JavascriptExecutor) driver;
    		    js.executeScript("window.scrollBy(0,500);");
    	 }
    	 
    	 public void scrollToElement(WebDriver driver,WebElement element) {
    		    JavascriptExecutor js = (JavascriptExecutor) driver;
    		    js.executeScript("arguments[0].scrollIntoView(true);", element);
    		}
    	 
    	 public double convertAmount(String text) {
    	        return Double.parseDouble(text.replaceAll("[^0-9.]", ""));
    	    }
    
    
}
