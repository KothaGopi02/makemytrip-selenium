package stepdefinitions;

import org.openqa.selenium.WebDriver;

import baseclass.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.HomePage;

public class Hooks {
	
	public static WebDriver driver;
	public static HomePage homePage;
	
	@Before
	public void setUp() {
		driver = DriverSetup.getDriver();
		driver.get("https://www.makemytrip.com");
		homePage = new HomePage(driver);
		homePage.closeLoginPopup();
	}
	
	@After
	public void tearDown() {
		DriverSetup.quitDriver();
	}
}
