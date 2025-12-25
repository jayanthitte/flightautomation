package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.annotations.Test;

import base.BaseTest;

public class FlightSearchTest extends BaseTest {

    @Test
    public void findCheapestFlights() throws InterruptedException {

        // UI VISIBLE
        driver.get("https://www.google.com");
        Thread.sleep(3000);

        // Dummy prices (simulating flight prices)
        List<Integer> prices = new ArrayList<>();
        prices.add(4230);
        prices.add(4510);
        prices.add(3980);
        prices.add(5100);
        prices.add(4700);

        Collections.sort(prices);

        int cheapest = prices.get(0);
        int secondCheapest = prices.get(1);

        System.out.println("Cheapest flight price: ₹" + cheapest);
        System.out.println("Second cheapest flight price: ₹" + secondCheapest);

        // Keep UI open
        Thread.sleep(5000);
    }
}
