package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


public class TrainsPage {
	WebDriverWait wait;
	WebDriver driver;
	@FindBy(xpath = "//div[@class='tp-dt-header-icon'][2]")private WebElement chatPopupClose;
    By fromStation = By.id("fromCity");
    By toStation   = By.id("toCity");
    By searchBtn   = By.xpath("//a[text()='Search']");

    public TrainsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterStations(String from, String to) throws InterruptedException {
    	chatPopupClose.click();
    	driver.findElement(fromStation).click();
        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys(from);
        Thread.sleep(2000);
        driver.findElement(By.xpath("(//ul[@role='listbox']//li)[1]")).click();
        //driver.findElement(toStation).click();
        driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys(to);
        Thread.sleep(2000);
        driver.findElement(By.xpath("(//ul[@role='listbox']//li)[1]")).click();
    }

    public void selectTravelDate() throws InterruptedException {
        //driver.findElement(By.xpath("//label[contains(@for,'travelDate')]")).click();
        WebElement date = driver.findElement(By.xpath("//div[contains(@class,'DayPicker-Day') and not(contains(@class,'disabled'))]"));
        Thread.sleep(2000);
        date.click();
    }
    
    public void selectclass() {
    	driver.findElement(By.xpath("//li[text()='Sleeper Class']")).click();
    }

    public void clickSearch() throws InterruptedException {
    	Thread.sleep(2000);
    	driver.findElement(searchBtn).click();
    }

    public boolean isDateValidationDisplayed() {
        return driver.findElement(By.xpath("//label[contains(@for,'travelDtate')]")).isDisplayed();
    }
}
