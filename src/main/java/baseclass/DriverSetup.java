package baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverSetup {
	
	private static WebDriver driver;
	static ChromeOptions options;
	public static WebDriver getDriver() {
		if (driver == null) {
			WebDriverManager.chromedriver().setup();
			options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--disable-http2");
            options.addArguments("--window-size=1920,1080");
            options.addArguments(
            		  "--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) " +
            		  "AppleWebKit/537.36 (KHTML, like Gecko) " +
            		  "Chrome/120.0.0.0 Safari/537.36"
            		);
            driver = new ChromeDriver(options);
			//driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
        return driver;
    }

    public static void quitDriver() {
    	if (driver != null) {
    		driver.quit();
    		driver = null;
    	}
    }
}
