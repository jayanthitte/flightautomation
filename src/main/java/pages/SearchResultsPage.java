package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Comparator;
import java.util.List;

public class SearchResultsPage {

    WebDriver driver;

    By flightPrices = By.xpath("//div[@class='priceSection']//span");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void printTwoCheapestFlights() {

        List<WebElement> prices = driver.findElements(flightPrices);

        prices.stream()
                .map(p -> p.getText().replace("₹", "").replace(",", ""))
                .map(Integer::parseInt)
                .sorted(Comparator.naturalOrder())
                .limit(2)
                .forEach(price ->
                        System.out.println("Cheapest Flight Price: ₹" + price));
    }
}
