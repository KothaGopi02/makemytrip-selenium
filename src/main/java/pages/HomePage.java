package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;
	@FindBy(xpath = "//div[@class='tp-dt-header-icon'][2]")
    private WebElement chatPopupClose;
    // Login popup
    By closePopup = By.xpath("//span[@class='commonModal__close']");

    // Top navigation
    By flightsTab = By.xpath("//li[@data-cy='menu_Flights']");
    By hotelsTab  = By.xpath("//li[@data-cy='menu_Hotels']");
    By trainsTab  = By.xpath("//li[@data-cy='menu_Trains']");

    // Search fields
    By fromCity = By.id("fromCity");
    By toCity   = By.id("toCity");
    By departure = By.xpath("//span[text()='Departure']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void closeLoginPopup() {
        try {
            driver.findElement(closePopup).click();
            chatPopupClose.click();
        } catch (Exception ignored) {}
    }

    public boolean isFlightsVisible() {
        return driver.findElement(flightsTab).isDisplayed();
    }

    public boolean isHotelsVisible() {
        return driver.findElement(hotelsTab).isDisplayed();
    }

    public boolean isTrainsVisible() {
        return driver.findElement(trainsTab).isDisplayed();
    }

    public boolean isFromVisible() {
        return driver.findElement(fromCity).isDisplayed();
    }

    public boolean isToVisible() {
        return driver.findElement(toCity).isDisplayed();
    }

    public boolean isDepartureVisible() {
        return driver.findElement(departure).isDisplayed();
    }

    public void clickFlights() {
        driver.findElement(flightsTab).click();
    }

    public void clickHotels() {
        driver.findElement(hotelsTab).click();
    }

    public void clickTrains() {
        driver.findElement(trainsTab).click();
    }
}