package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    By flightsTab = By.xpath("//span[text()='Flights']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openSite() {
        driver.get("https://www.makemytrip.com/");
    }

    public void navigateToFlights() {
        driver.findElement(flightsTab).click();
    }
}
