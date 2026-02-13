	package pages;

	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	import baseclass.DriverSetup;
	import utils.WaitUtils;

	public class HotelsPage {

	    private WebDriver driver;
	    private WaitUtils wait;

	    @FindBy(id = "city")
	    private WebElement cityField;

	    @FindBy(xpath = "//label[contains(@for,'checkin')]")
	    private WebElement checkin;

	    @FindBy(xpath = "//label[contains(@for,'checkout')]")
	    private WebElement checkout;

	    @FindBy(xpath = "//button[contains(text(),'Search')]")
	    private WebElement searchbtn;

	    @FindBy(xpath = "//div[contains(@class,'hotelCard')]")
	    private WebElement hotelcard;

	    
	    private By cityFieldBy = By.id("city");
	    private By cityInputBy = By.xpath("(//input[@placeholder])[1]");
	    private By citySuggestionBy = By.xpath("//div[@role='listbox']//p");
	    private By checkinBy = By.xpath("//label[contains(@for,'checkin')]");
	    private By dayEnabledBy = By.xpath("//div[contains(@class,'DayPicker-Day') and not(contains(@class,'disabled'))]");
	    private By applyButtonBy = By.xpath("//button[text()='APPLY']");
	    private By hotelCardBy = By.xpath("//div[contains(@class,'hotelCard')]");

	    public HotelsPage(WebDriver driver2) {
	        this.driver = DriverSetup.getDriver();
	        this.wait = new WaitUtils(driver);
	        PageFactory.initElements(driver, this);
	    }

	    public void searchHotels(String city, boolean withDates) throws InterruptedException {
	    	
	        wait.waitForClick(cityFieldBy);
	        WebElement input = wait.waitForVisibility(cityInputBy);
	        input.clear();
	        input.sendKeys(city);
	        Thread.sleep(3000);
	        wait.waitForClick(citySuggestionBy);

	        if (withDates) {
	            wait.waitForClick(checkinBy);

	            WebElement firstEnabled = driver.findElement(dayEnabledBy);
	            firstEnabled.click();

	            List<WebElement> enabledDays =
	                    driver.findElements(dayEnabledBy);
	            if (enabledDays.size() > 1) {
	                enabledDays.get(1).click();
	            }
	        }

	        List<WebElement> apply = driver.findElements(applyButtonBy);
	        if (!apply.isEmpty() && apply.get(0).isDisplayed()) {
	            apply.get(0).click();
	        }

	        
	    }
	    public void clickSearch() {
	    	((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchbtn);
	    }

	    public boolean isResultsPageDisplayed() {
	        return driver.getCurrentUrl().contains("/hotels/hotel-listing");
	    }

	    public SearchResultsPage openFirstHotelDetails() {
	        wait.waitForClick(hotelCardBy);
	        return new SearchResultsPage(driver);
	    }
	    public boolean isHotelsPageLoaded() {
	        return wait.waitForVisibility(cityFieldBy).isDisplayed();
	    }

	}