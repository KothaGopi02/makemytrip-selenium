package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage {
	
	WebDriver driver;

    By results = By.xpath("//div[contains(@class,'listing')]");
    By price   = By.xpath("//*[contains(text(),'₹')]");
    By firstResult = By.xpath("(//div[contains(@class,'listing')])[1]");
    By flightCards = By.xpath("//div[contains(@class, 'flightCard')]");
    By trainCards = By.xpath("//div[contains(@class,'ListingCard')]");
    
    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isResultsDisplayed() {
        return driver.getCurrentUrl().contains("/flight/search");
    }

    public void applyPriceFilter() {
        driver.findElement(By.xpath("//span[contains(text(),'Price')]")).click();
    }

    public void applyRatingFilter() {
        driver.findElement(By.xpath("//span[contains(text(),'Rating')]")).click();
    }

    public void sortByPrice() {
        driver.findElement(By.xpath("//span[contains(text(),'Price')]")).click();
    }

    public void clearFilters() {
        driver.findElement(By.xpath("//span[contains(text(),'Clear')]")).click();
    }

    public void openFirstResult() {
        driver.findElement(firstResult).click();
    }

    public boolean isDetailsPageDisplayed() {
        return driver.getTitle().length() > 0;
    }

    public boolean isPriceDisplayed() {
        return driver.findElements(price).size() > 0;
    }
    
    public boolean areFlightsDisplayed() {
    	return driver.findElements(flightCards).size() > 0;
    }

	public boolean areTrainsDisplayed() {
		return driver.findElements(trainCards).size() > 0; 
	}
}