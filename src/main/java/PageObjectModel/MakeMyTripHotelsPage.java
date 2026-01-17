package PageObjectModel;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.webdriverUtilityClass;

public class MakeMyTripHotelsPage {
	public webdriverUtilityClass wLib;
	public WebDriver driver;
	
@FindBy(xpath="//span[@class='commonModal__close']")
private WebElement initialPopup;

@FindBy(xpath="//li[@class='menu_Hotels']")
private WebElement hotelTab;

@FindBy(id="city")
private WebElement city;

@FindBy(xpath="//input[@placeholder='Where do you want to stay?']")
private WebElement selectCity;

@FindBy(xpath="(//div[@role='listbox']/descendant::p[normalize-space()='City in Maharashtra']")
private WebElement selectMumbai;

@FindBy(id="checkin")
private WebElement checkIn;

@FindBy(xpath="//div[contains(@class,'DayPicker-Day--today')]")
private WebElement currentDate;

@FindBy(xpath="//div[contains(@class,'DayPicker-Day--today')]/following-sibling::div[1]")
private WebElement checkOut;

@FindBy(id="hsw_search_button")
private WebElement search;

@FindBy(xpath="(//div[@role='listbox'])[1]")
private WebElement cityLists;

@FindBy(xpath="//p[@id='hlistpg_hotel_name']")
private WebElement hotelList;

@FindBy(xpath="(//div[@role='listbox'])[1]")
private List<WebElement> cityList;

public MakeMyTripHotelsPage(WebDriver driver) {
	this.driver = driver;
    this.wLib = new webdriverUtilityClass();
    PageFactory.initElements(driver, this);
}


public void searchHotels() throws Throwable {
	wLib.chromeOption();
	initialPopup.click();
	hotelTab.click();
	city.click();
	selectCity.click();
	selectCity.sendKeys(Keys.CONTROL, "a");
	selectCity.sendKeys(Keys.DELETE);
	selectCity.sendKeys("Mumbai");
	Thread.sleep(5000);
	String cit="City in Maharashtra";
	
	//List<WebElement> cityList = driver.findElements(By.xpath("(//div[@role='listbox'])[1]"));
	wLib.selectDropDownWithoutSelectTag(cityList, cit);

	checkIn.click();
	currentDate.click();
   checkOut.click(); 	
   wLib.clickRandom(driver);


//search.click();
Thread.sleep(5000);

WebElement searchBtn = driver.findElement(By.id("hsw_search_button"));
((JavascriptExecutor) driver).executeScript(
        "arguments[0].click();", searchBtn);

List<WebElement> hotels = driver.findElements(
        By.xpath("//p[@id='hlistpg_hotel_name']"));

System.out.println("Total hotels found: " + hotels.size());
for (WebElement hotel : hotels) {
    System.out.println(hotel.getText());
}

}

}
