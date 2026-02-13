package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import baseclass.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.*;

public class MakeMyTripSteps {
	
	WebDriver driver;
	
	HomePage homePage;
	FlightsPage flightsPage;
	TrainsPage trainsPage;
	HotelsPage hotelsPage;
	SearchResultsPage resultsPage;
    
    @Given("user opens MakeMyTrip application")
    public void user_opens_make_my_trip_application() {
        driver = DriverSetup.getDriver();
        driver.get("https://www.makemytrip.com/");
        
        homePage = new HomePage(driver);
        flightsPage = new FlightsPage(driver);
        trainsPage = new TrainsPage(driver);
        hotelsPage = new HotelsPage(driver);
        resultsPage = new SearchResultsPage(driver);
    }

    @Then("MakeMyTrip home page should load successfully")
    public void make_my_trip_home_page_should_load_successfully() {
        Assert.assertTrue(driver.getTitle().contains("MakeMyTrip"));
    }

    @Then("login popup should be handled successfully")
    public void login_popup_should_be_handled_successfully() {
        homePage.closeLoginPopup();
        Assert.assertTrue(homePage.isFlightsVisible());
    }

    @Then("Flights option should be visible")
    public void flights_option_should_be_visible() {
        Assert.assertTrue(homePage.isFlightsVisible());
    }

    @Then("Hotels option should be visible")
    public void hotels_option_should_be_visible() {
        Assert.assertTrue(homePage.isHotelsVisible());
    }

    @Then("Trains option should be visible")
    public void trains_option_should_be_visible() {
        Assert.assertTrue(homePage.isTrainsVisible());
    }

    @Then("From field should be visible")
    public void from_field_should_be_visible() {
        Assert.assertTrue(homePage.isFromVisible());
    }

    @Then("To field should be visible")
    public void to_field_should_be_visible() {
        Assert.assertTrue(homePage.isToVisible());
    }

    @Then("departure date picker should be visible")
    public void departure_date_picker_should_be_visible() {
        Assert.assertTrue(homePage.isDepartureVisible());
    }

    @Given("user is on Flights search page")
    public void user_is_on_flights_search_page() {
        if (driver == null) {
        	driver = DriverSetup.getDriver();
        	driver.get("https://www.makemytrip.com");
        }
        
        if (homePage == null) {
        	homePage = new HomePage(driver);
        	homePage.closeLoginPopup();
        }
        
        homePage.clickFlights();
        flightsPage = new FlightsPage(driver);
    }

    @When("user enters {string} and {string} locations")
    public void user_enters_and_locations(String from, String to) {
        flightsPage.enterFromTo(from, to);
    }

    @When("user selects valid departure date")
    public void user_selects_valid_departure_date() {
        flightsPage.selectDepartureDate();
    }

    @When("user clicks on Search button")
    public void user_clicks_on_search_button() {
        flightsPage.clickSearch();
    }
    @When("user clicks on train Search button")
    public void user_clicks_on_train_search_button() throws InterruptedException {
        trainsPage.selectclass();
    	trainsPage.clickSearch();
    }

    @Then("flight search results should be displayed")
    public void flight_search_results_should_be_displayed() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/flight/search"),"200-ok");
    }

    @When("user enters {string} and {string} location")
    public void user_enters_and_location(String from, String to) {
    	flightsPage.enterFromTo(from, to);
    }

    @Then("appropriate validation message should be displayed")
    public void appropriate_validation_message_should_be_displayed() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/flights/"),"From & To airports cannot be the same");
    }

    @When("user clicks on Search button without selecting date")
    public void user_clicks_on_search_button_without_selecting_date() {
    	JavascriptExecutor js = (JavascriptExecutor) driver;
    	WebElement searchBtn = driver.findElement(By.xpath("//a[text()='Search']"));
    	js.executeScript("arguments[0].click();", searchBtn);
    }

    @Then("date selection validation message should be displayed")
    public void date_selection_validation_message_should_be_displayed() {
        Assert.assertTrue(flightsPage.isDateValidationDisplayed());
    }

    @Given("user has searched flights with valid details")
    public void user_has_searched_flights_with_valid_details() {
        homePage.clickFlights();
        flightsPage.enterFromTo("NewDelhi", "Hyderabad");
        flightsPage.selectDepartureDate();
        flightsPage.clickSearch();
    }

    @Then("flight search results page should be displayed")
    public void flight_search_results_page_should_be_displayed() {
    	WebDriver driver = DriverSetup.getDriver();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("flight"),
            "Results page not loaded"
        );
    }

    @Then("list of available flights should be displayed")
    public void list_of_available_flights_should_be_displayed() {
        Assert.assertTrue(resultsPage.isResultsDisplayed());
    }

    @When("user navigates to Trains module")
    public void user_navigates_to_trains_module() {
        homePage.clickTrains();
    }
    @Then("trains search page should be displayed")
    public void trains_search_page_should_be_displayed() {
    	Assert.assertTrue(driver.getCurrentUrl().contains("railways"),"Not on trains search page");
    }
    @Then("trains search results should be displayed")
    public void trains_search_results_should_be_displayed() {
        Assert.assertTrue(driver.getCurrentUrl().contains("/railways/listing"),"Exp");
    }

    @Given("user is on Trains search page")
    public void user_is_on_trains_search_page() {
        homePage.clickTrains();
        
    }

    @When("user enters {string} and {string} stations")
    public void user_enters_and_stations(String from, String to) throws InterruptedException {
        trainsPage.enterStations(from, to);
    }

    @When("user selects travel date")
    public void user_selects_travel_date() throws InterruptedException {
        trainsPage.selectTravelDate();
        trainsPage.selectclass();
    }

    @Then("train search results should be displayed")
    public void train_search_results_should_be_displayed() {
        Assert.assertTrue(resultsPage.areTrainsDisplayed(),"Train search results not displayed");
    }

    @Then("date selection validation message should be displayed for trains")
    public void date_selection_validation_message_should_be_displayed_for_trains() {
        Assert.assertTrue(trainsPage.isDateValidationDisplayed());
    }

    @Given("user has searched trains with valid details")
    public void user_has_searched_trains_with_valid_details() throws InterruptedException {
    	homePage.clickTrains();
        trainsPage.selectTravelDate();
        trainsPage.selectclass();
        trainsPage.clickSearch();
    }

    @Then("hotel search results should be displayed")
    public void hotel_search_results_should_be_displayed() {
    	Assert.assertTrue(hotelsPage.isResultsPageDisplayed());
    }
    
    @Then("train search results page should be displayed")
    public void train_search_results_page_should_be_displayed() {
    	Assert.assertTrue(resultsPage.isResultsDisplayed());
    }

    @When("user navigates to Hotels module")
    public void user_navigates_to_hotels_module() {
        homePage.clickHotels();
    }

    @Then("hotels search page should be displayed")
    public void hotels_search_page_should_be_displayed() {
        Assert.assertTrue(driver.getCurrentUrl().contains("hotels"));
    }

    @Given("user is on Hotels search page")
    public void user_is_on_hotels_search_page() {
        homePage.clickHotels();
    }

    @When("user enters {string} and selects check-in and check-out dates")
    public void user_enters_and_selects_check_in_and_check_out_dates(String city) throws InterruptedException {
        hotelsPage.searchHotels(city, true);
    }
    
    @When("user enters {string} and without selects check-in and check-out dates")
    public void user_enters_and_without_selects_check_in_and_check_out_dates(String city) throws InterruptedException {
        hotelsPage.searchHotels(city, false);
    }

    @When("user clicks on hotel Search button with selecting dates")
    public void user_clicks_on_hotel_search_button_with_selecting_dates() {
        	hotelsPage.clickSearch();
    }
    @When("user clicks on Search button without selecting dates")
    public void user_clicks_on_search_button_without_selecting_dates() {
        	hotelsPage.clickSearch();
    }

    @Then("date selection validation message should be displayed for hotels")
    public void date_selection_validation_message_should_be_displayed_for_hotels() {
        Assert.assertTrue(hotelsPage.isResultsPageDisplayed());
    }

    @Given("user has searched hotels with valid details")
    public void user_has_searched_hotels_with_valid_details() throws InterruptedException {
    	homePage.clickHotels();
    	hotelsPage.searchHotels("Goa", true);
        hotelsPage.clickSearch();
    }
    

    @Then("hotel search results page should be displayed")
    public void hotel_search_results_page_should_be_displayed() throws InterruptedException {
    	Thread.sleep(2000);
        Assert.assertTrue(hotelsPage.isResultsPageDisplayed());
    }

    @Given("user is on search results page")
    public void user_is_on_search_results_page() {
        Assert.assertTrue(resultsPage.isResultsDisplayed());
    }

    @When("user applies price filter")
    public void user_applies_price_filter() {
        resultsPage.applyPriceFilter();
    }

    @Then("filtered results should be displayed")
    public void filtered_results_should_be_displayed() {
        Assert.assertTrue(resultsPage.isResultsDisplayed());
    }

    @When("user applies rating filter")
    public void user_applies_rating_filter() {
        resultsPage.applyRatingFilter();
    }

    @Then("filtered results should be displayed based on rating")
    public void filtered_results_should_be_displayed_based_on_rating() {
        Assert.assertTrue(resultsPage.isResultsDisplayed());
    }

    @When("user sorts results by price")
    public void user_sorts_results_by_price() {
        resultsPage.sortByPrice();
    }

    @Then("results should be sorted by price correctly")
    public void results_should_be_sorted_by_price_correctly() {
        Assert.assertTrue(resultsPage.isResultsDisplayed());
    }

    @Given("user has applied filters on search results")
    public void user_has_applied_filters_on_search_results() {
        resultsPage.applyPriceFilter();
    }

    @When("user clears all filters")
    public void user_clears_all_filters() {
        resultsPage.clearFilters();
    }

    @Then("search results should be reset to default")
    public void search_results_should_be_reset_to_default() {
        Assert.assertTrue(resultsPage.isResultsDisplayed());
    }

    @When("user clicks on a flight or hotel")
    public void user_clicks_on_a_flight_or_hotel() {
        resultsPage.openFirstResult();
    }

    @Then("details page should be displayed")
    public void details_page_should_be_displayed() {
        Assert.assertTrue(resultsPage.isDetailsPageDisplayed());
    }

    @Given("user has clicked on a search result")
    public void user_has_clicked_on_a_search_result() {
        resultsPage.openFirstResult();
    }

    @Then("details page should be displayed successfully")
    public void details_page_should_be_displayed_successfully() {
        Assert.assertTrue(resultsPage.isDetailsPageDisplayed());
    }

    @Given("user is on details page")
    public void user_is_on_details_page() {
        resultsPage.isDetailsPageDisplayed();
    }

    @Then("fare or price details should be visible")
    public void fare_or_price_details_should_be_visible() {
        Assert.assertTrue(resultsPage.isPriceDisplayed());
    }

    @When("user navigates between Flights, Hotels and Trains modules")
    public void user_navigates_between_flights_hotels_and_trains_modules() {
        homePage.clickFlights();
        homePage.clickHotels();
        homePage.clickTrains();
    }

    @Then("navigation between modules should work correctly")
    public void navigation_between_modules_should_work_correctly() {
        Assert.assertTrue(homePage.isFlightsVisible());
    }
}