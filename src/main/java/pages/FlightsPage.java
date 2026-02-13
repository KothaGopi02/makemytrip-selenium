package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlightsPage {
	
	WebDriver driver;

    @FindBy(id= "fromCity") WebElement city;
    By toCity   = By.id("toCity");
    By searchBtn = By.xpath("//a[text()='Search']");
    By dateValidation = By.xpath("//span[text()='Departure']");
    @FindBy(xpath = "//div[@class='tp-dt-header-icon'][2]")private WebElement chatPopupClose;
    

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterFromTo(String from, String to) {
    	chatPopupClose.click();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    	new Actions(driver).moveToElement(city).doubleClick().perform();
        // Close any coachmark overlay
        //wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("coachmark")));
        
        //city.click();
        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys(from);
        driver.findElement(By.xpath("(//ul[@role='listbox']//li)[1]")).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.id("toCity"))).click();
        driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys(to);
        driver.findElement(By.xpath("(//ul[@role='listbox']//li)[1]")).click();
    }

    public void selectDepartureDate() {
        driver.findElement(By.xpath("//span[text()='Departure']")).click();
        driver.findElement(By.xpath("//div[contains(@class,'DayPicker-Day') and not(contains(@class,'disabled'))]")).click();
    }

    public void clickSearch() {
        driver.findElement(searchBtn).click();
    }

    public boolean isValidationMessageDisplayed() {
        return driver.getPageSource().contains("same city");
    }

    public boolean isDateValidationDisplayed() {
        return driver.getPageSource().contains("departure");
    }

	public boolean isResultsDisplayed() {
		return driver.findElements(By.xpath("//div[@class='flightCard']")).size() > 0;
	}
}