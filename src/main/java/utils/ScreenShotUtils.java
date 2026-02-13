package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.Scenario;

public class ScreenShotUtils {

    private static final String DIR = "target/extent/screenshots/";

    public static void captureAndAttach(WebDriver driver, Scenario scenario) {

        try {
            byte[] screenshotBytes =((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            String fileName =scenario.getName().replaceAll("[^a-zA-Z0-9]", "_") + ".png";
            File folder = new File(DIR);
            if (!folder.exists()) {
                folder.mkdirs();
            }
            FileUtils.writeByteArrayToFile(
                    new File(DIR + fileName),
                    screenshotBytes
            );

            scenario.attach(screenshotBytes,"image/png","Failure Screenshot");

        } catch (IOException e) {
            System.out.println("Screenshot capture failed: " + e.getMessage());
        }
    }
}