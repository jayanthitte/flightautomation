package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FlightsPage {

    WebDriver driver;

    By fromCity = By.id("fromCity");
    By toCity = By.id("toCity");
    By searchButton = By.xpath("//a[text()='Search']");

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterSource(String source) {
        driver.findElement(fromCity).click();
        driver.switchTo().activeElement().sendKeys(source);
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
    }

    public void enterDestination(String destination) {
        driver.findElement(toCity).click();
        driver.switchTo().activeElement().sendKeys(destination);
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
    }

    public void selectNextMonthDate() {
        LocalDate date = LocalDate.now().plusMonths(1).withDayOfMonth(15);
        String formattedDate =
                date.format(DateTimeFormatter.ofPattern("EEE MMM dd yyyy"));

        driver.findElement(
                By.xpath("//div[@aria-label='" + formattedDate + "']")
        ).click();
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }
}
